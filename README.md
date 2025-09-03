# Voyages & Affaires — Monorepo

Objectif: Application web pour mettre en relation des entreprises et leurs voyageurs professionnels via un algorithme de matching (destination, dates, périmètre, objet, langues/tags).

Stack: Angular 17 (frontend), Spring Boot 3 Java 17 (microservices REST), PostgreSQL 16 (+ pgvector), RabbitMQ, Spring Cloud Gateway, Eureka.

## Arborescence

- docker/
  - docker-compose.yml
  - postgres/initdb/*.sql (DDL + seeds)
- services/
  - auth-service/
  - entreprise-service/
  - employe-service/
  - voyage-service/
  - matching-ia-service/
  - invitation-voyage-service/
  - forum-service/
  - notification-service/
  - audit-log-service/
  - gateway/
  - discovery/
- front/
- openapi/ (liens directs stockés dans chaque service)
- scripts/

## Démarrage (dev)

Prérequis: Docker Desktop.

- npm run dev:up (lance Postgres + RabbitMQ + Eureka + Gateway + services + front; build jars en image via multi-stage Dockerfiles)
- npm run dev:down (arrêt et volumes supprimés)
- npm run seed (réapplique les seeds SQL si nécessaire)

Démarrage local (Windows/PowerShell):
1. Ouvrir Docker Desktop
2. À la racine du repo: `npm run dev:up`
3. Vérifier:
   - Eureka: http://localhost:8761
   - Gateway health: http://localhost:8080/actuator/health
   - Front (dev): http://localhost:4200
4. Auth (exemple):
   - `curl -s -X POST http://localhost:8080/auth/login -H "Content-Type: application/json" -d '{"email":"demo@alpha","role":"EMPLOYE"}'`
   - Copier `accessToken` dans LocalStorage si besoin
5. Événements:
   - Créer un voyage (POST /voyages) puis vérifier les logs des services matching/invitation

Swagger via Gateway: http://localhost:8080/api/docs (placeholder; voir docs par service: http://localhost:PORT/swagger-ui.html)

## Services & Ports (par défaut)

- API Gateway: 8080
- Eureka Discovery: 8761
- Postgres (pgvector): 5432
- RabbitMQ: 15672 (UI) / 5672 (AMQP)
- Services: mappés 8101..8110 (voir compose)
- Frontend Angular: 4200 (proxy via Gateway en prod)
- AI Matching (Python FastAPI): 8000 (appelé par matching-ia-service via `AI_MATCHING_URL`)

## Sécurité

- JWT (access + refresh) — clés/secret via variables d’environnement (voir docker-compose.yml)
- RBAC: SUPER_ADMIN, ENTREPRISE_ADMIN, EMPLOYE
- CORS contrôlé au Gateway, validation Bean Validation, logs d’accès, masquage PII, pagination sécurisée, ETags

## Scripts utiles

- npm run reindex — (Matching IA) requête POST /matching/reindex
- npm run seed — réapplique des données de démo

## Frontend (Angular 17)

- Architecture: core (guards, interceptors, services), shared (Material, forms), features (auth, voyages, matching, forum, dashboard)
- UI/UX: Angular Material + TailwindCSS (voir tailwind.config.js), toolbar + responsive layout, formulaires clairs
- Services: `AuthService`, `VoyageService`, `ForumService` pour isoler l’accès HTTP
- Sécurité: `JwtInterceptor` (Bearer), `ErrorInterceptor` (401), `AuthGuard`

## IA Matching (Python)

- Service FastAPI dans `services/ai-matching` exposant `/api/match?voyageId=...` et `/api/reindex`
- Algorithme: Cosine similarity via TF‑IDF minimal (scikit‑learn)
- Intégration: `matching-ia-service` appelle le service Python via `AI_MATCHING_URL`

## Diagrams

Voir C4 L1/L2 dans ce README (rendus par l’assistant) et les fichiers OpenAPI par service (dans chaque dossier de service: openapi.yaml).
