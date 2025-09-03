# ADR-001 — Choix techniques

- Microservices Spring Boot 3 / Java 17, REST, OpenAPI par service
- Découverte de services: Eureka; API Gateway: Spring Cloud Gateway
- Base de données: Postgres 16; un schéma/base par service; pgvector pour Matching-IA
- Messaging: RabbitMQ; évènements: voyage.created, match.found, invitation.sent
- Front: Angular 17 (Standalone), Angular Material + Tailwind, i18n, thème clair/sombre
- Conteneurs: Docker + docker-compose; CI GitHub Actions (à ajouter)
- Sécurité: JWT (access+refresh), RBAC (SUPER_ADMIN, ENTREPRISE_ADMIN, EMPLOYE)
