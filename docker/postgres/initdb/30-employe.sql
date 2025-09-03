\connect employe_db

CREATE TABLE IF NOT EXISTS employes (
  id UUID PRIMARY KEY,
  entreprise_id UUID NOT NULL,
  email TEXT NOT NULL UNIQUE,
  prenom TEXT,
  nom TEXT,
  poste TEXT,
  langues TEXT[],
  tags TEXT[],
  preferences JSONB,
  created_at TIMESTAMPTZ DEFAULT now(),
  last_login_at TIMESTAMPTZ
);

CREATE INDEX IF NOT EXISTS idx_employes_email ON employes(email);
CREATE INDEX IF NOT EXISTS idx_employes_tags ON employes USING GIN (tags);
