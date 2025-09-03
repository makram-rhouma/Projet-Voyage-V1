\connect matching_db

-- embeddings dimension configurable; default 384
CREATE TABLE IF NOT EXISTS voyage_embeddings (
  voyage_id UUID PRIMARY KEY,
  entreprise_id UUID NOT NULL,
  objet TEXT,
  notes TEXT,
  langues TEXT[],
  tags TEXT[],
  embedding vector(384),
  destination_pays TEXT,
  destination_ville TEXT,
  lat DOUBLE PRECISION,
  lng DOUBLE PRECISION,
  perimetre_km INT,
  date_debut DATE,
  date_fin DATE,
  created_at TIMESTAMPTZ DEFAULT now()
);

CREATE TABLE IF NOT EXISTS matches (
  id UUID PRIMARY KEY,
  voyage_id_source UUID NOT NULL,
  voyage_id_cible UUID NOT NULL,
  score DOUBLE PRECISION NOT NULL,
  explanations JSONB,
  created_at TIMESTAMPTZ DEFAULT now()
);

CREATE INDEX IF NOT EXISTS idx_voyage_embeddings_vector ON voyage_embeddings USING ivfflat (embedding vector_cosine_ops);
CREATE INDEX IF NOT EXISTS idx_matches_source ON matches (voyage_id_source);
