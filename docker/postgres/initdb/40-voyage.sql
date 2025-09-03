\connect voyage_db

CREATE TYPE voyage_objet AS ENUM ('SEMINAIRE','VISITE','REUNION','FORMATION','CONFERENCE','AUTRE');

CREATE TABLE IF NOT EXISTS voyages (
  id UUID PRIMARY KEY,
  entreprise_id UUID NOT NULL,
  employe_id UUID NOT NULL,
  destination_pays TEXT NOT NULL,
  destination_ville TEXT,
  lat DOUBLE PRECISION,
  lng DOUBLE PRECISION,
  perimetre_km INT NOT NULL DEFAULT 5,
  objet voyage_objet NOT NULL,
  date_debut DATE NOT NULL,
  date_fin DATE NOT NULL,
  budget NUMERIC(12,2),
  notes TEXT,
  created_at TIMESTAMPTZ DEFAULT now()
);

CREATE INDEX IF NOT EXISTS idx_voyages_destination_dates ON voyages (destination_pays, destination_ville, date_debut, date_fin);
CREATE INDEX IF NOT EXISTS idx_voyages_objet ON voyages (objet);
