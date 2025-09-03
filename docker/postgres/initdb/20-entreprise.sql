\connect entreprise_db

CREATE TABLE IF NOT EXISTS entreprises (
  id UUID PRIMARY KEY,
  raison_sociale TEXT NOT NULL,
  siret TEXT,
  domaines_activite TEXT[],
  adresse TEXT,
  pays TEXT,
  site_web TEXT,
  created_at TIMESTAMPTZ DEFAULT now()
);
