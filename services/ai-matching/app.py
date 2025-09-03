from fastapi import FastAPI, Query
from typing import List, Dict, Any
from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.metrics.pairwise import cosine_similarity
from datetime import datetime
import json
import os

app = FastAPI(title="AI Matching Service", version="0.3.0")

# Very simple in-memory demo data (would be fetched from voyage-service in real life)
VOYAGES = [
    {"id": "1", "destination": "Paris", "domaine": "Tech", "objectif": "Conférence", "date": "2025-09-15"},
    {"id": "2", "destination": "Berlin", "domaine": "Finance", "objectif": "Salon", "date": "2025-09-20"},
    {"id": "3", "destination": "Paris", "domaine": "Tech", "objectif": "Client", "date": "2025-10-10"},
]

INDEX_PATH = os.environ.get("INDEX_FILE", "./index.json")
_cached = {
    "vectorizer": None,
    "matrix": None,
    "ids": []
}


def vectorize(v: Dict[str, Any]) -> str:
    return f"{v.get('destination','')} {v.get('domaine','')} {v.get('objectif','')}"


def date_weight(d1: str, d2: str) -> float:
    try:
        dt1 = datetime.fromisoformat(d1)
        dt2 = datetime.fromisoformat(d2)
        diff_days = abs((dt1 - dt2).days)
        # 0 days => 1.0 weight, 365+ days => ~0.0
        return max(0.0, 1.0 - min(diff_days / 365.0, 1.0))
    except Exception:
        return 0.5


def geo_weight(dest1: str, dest2: str) -> float:
    # naive: exact destination match gets 1.0, else 0.7 partial startswith, else 0.4
    if not dest1 or not dest2:
        return 0.5
    if dest1.strip().lower() == dest2.strip().lower():
        return 1.0
    if dest1.strip().lower().startswith(dest2.strip().lower()) or dest2.strip().lower().startswith(dest1.strip().lower()):
        return 0.7
    return 0.4


def build_index():
    corpus = [vectorize(v) for v in VOYAGES]
    vect = TfidfVectorizer().fit(corpus)
    matrix = vect.transform(corpus)
    _cached["vectorizer"] = vect
    _cached["matrix"] = matrix
    _cached["ids"] = [v["id"] for v in VOYAGES]
    # persist reindex state
    try:
        with open(INDEX_PATH, "w", encoding="utf-8") as f:
            json.dump({
                "lastReindex": datetime.utcnow().isoformat(),
                "count": len(VOYAGES),
                "ids": _cached["ids"]
            }, f)
    except Exception:
        pass


# Build index at startup
build_index()


@app.get("/api/match", response_model=List[Dict[str, Any]])
async def match(voyageId: str = Query(...), k: int = Query(5, ge=1, le=50)):
    if _cached["vectorizer"] is None or _cached["matrix"] is None:
        build_index()
    try:
        target_idx = _cached["ids"].index(voyageId)
    except ValueError:
        return []

    target_vec = _cached["matrix"][target_idx]
    sims_all = cosine_similarity(target_vec, _cached["matrix"]).flatten()

    results: List[Dict[str, Any]] = []
    for idx, score in enumerate(sims_all):
        if idx == target_idx:
            continue
        v_other = VOYAGES[idx]
        v_target = VOYAGES[target_idx]
        w_date = date_weight(v_target.get("date", ""), v_other.get("date", ""))
        w_geo = geo_weight(v_target.get("destination", ""), v_other.get("destination", ""))
        final = 0.6 * float(score) + 0.2 * w_date + 0.2 * w_geo
        results.append({
            "voyageIdCible": v_other["id"],
            "score": round(final, 4),
            "explanations": {
                "cosine": round(float(score), 4),
                "dateWeight": round(w_date, 4),
                "geoWeight": round(w_geo, 4)
            }
        })

    results.sort(key=lambda x: x["score"], reverse=True)
    return results[:k]


@app.post("/api/reindex")
async def reindex():
    build_index()
    return {"status": "reindexed", "count": len(VOYAGES)}

@app.post("/api/chat")
async def chat(payload: Dict[str, Any]):
    prompt = (payload or {}).get("prompt", "").strip().lower()
    if not prompt:
        return {"reply": "Bonjour! Posez-moi une question sur les voyages d’affaires (préparation, matching, invitation…)."}

    # Very simple domain-guarded responses
    tips = []
    if "préparer" in prompt or "prepare" in prompt:
        tips.append("Checklist: passeport/visa, assurance, réservations, agenda des rendez-vous, cartes de visite.")
    if "partenaire" in prompt or "matching" in prompt:
        tips.append("Utilisez le matching par destination/date/domaine. Ajoutez des mots-clés clairs dans l’objectif.")
    if "invitation" in prompt:
        tips.append("Après la création d’un voyage, envoyez des invitations aux voyageurs compatibles depuis l’écran Matching.")
    if "sécurité" in prompt or "security" in prompt:
        tips.append("Ne partagez jamais de données sensibles dans le chat. Les accès se font via JWT et rôles.")

    if not tips:
        tips.append("Je réponds aux questions liées aux voyages d’affaires: préparation, matching, invitations, bonnes pratiques.")

    return {"reply": " ".join(tips)}
