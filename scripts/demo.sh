#!/usr/bin/env bash
set -euo pipefail

# Create a demo voyage then trigger matching
curl -s -X POST http://localhost:8104/voyages -H 'Content-Type: application/json' -d '{
  "destinationPays":"FR","destinationVille":"Paris","perimetreKm":10,
  "objet":"CONFERENCE","dateDebut":"2025-09-10","dateFin":"2025-09-13"
}' | tee /tmp/voyage.json

VID=$(jq -r '.id' /tmp/voyage.json)

curl -s http://localhost:8105/matching/voyages/$VID | jq '.'

curl -s -X POST http://localhost:8106/invitations-voyage/$VID/send | jq '.'
