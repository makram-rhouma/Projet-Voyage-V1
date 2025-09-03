\connect auth_db

CREATE TABLE IF NOT EXISTS users (
  id UUID PRIMARY KEY,
  entreprise_id UUID,
  email TEXT NOT NULL UNIQUE,
  password_hash TEXT NOT NULL,
  role TEXT NOT NULL CHECK (role IN ('SUPER_ADMIN','ENTREPRISE_ADMIN','EMPLOYE')),
  prenom TEXT,
  nom TEXT,
  poste TEXT,
  langues TEXT[],
  tags TEXT[],
  preferences JSONB,
  created_at TIMESTAMPTZ DEFAULT now(),
  last_login_at TIMESTAMPTZ
);

CREATE TABLE IF NOT EXISTS employee_invitations (
  id UUID PRIMARY KEY,
  entreprise_id UUID NOT NULL,
  email TEXT NOT NULL,
  token TEXT NOT NULL,
  status TEXT NOT NULL CHECK (status IN ('SENT','REGISTERED','EXPIRED')),
  expires_at TIMESTAMPTZ NOT NULL,
  created_at TIMESTAMPTZ DEFAULT now()
);

CREATE INDEX IF NOT EXISTS idx_users_email ON users(email);
