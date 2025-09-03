\connect invitation_db

CREATE TABLE IF NOT EXISTS invitations_voyage (
  id UUID PRIMARY KEY,
  voyage_id UUID NOT NULL,
  partenaire_employe_id UUID NOT NULL,
  status TEXT NOT NULL CHECK (status IN ('PENDING','ACCEPTED','DECLINED','EXPIRED')),
  sent_at TIMESTAMPTZ,
  responded_at TIMESTAMPTZ
);

CREATE INDEX IF NOT EXISTS idx_inv_voyage ON invitations_voyage (voyage_id);
