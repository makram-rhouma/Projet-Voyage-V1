-- Create service databases and pgvector extension where needed
CREATE DATABASE auth_db OWNER app;
CREATE DATABASE entreprise_db OWNER app;
CREATE DATABASE employe_db OWNER app;
CREATE DATABASE voyage_db OWNER app;
CREATE DATABASE matching_db OWNER app;
CREATE DATABASE invitation_db OWNER app;
CREATE DATABASE forum_db OWNER app;
CREATE DATABASE notification_db OWNER app;
CREATE DATABASE audit_db OWNER app;

\connect matching_db
CREATE EXTENSION IF NOT EXISTS vector;
