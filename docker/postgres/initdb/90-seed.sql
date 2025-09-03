-- DEMO SEED DATA

-- Entreprises
\connect entreprise_db
INSERT INTO entreprises (id, raison_sociale, siret, domaines_activite, adresse, pays, site_web) VALUES
  ('00000000-0000-0000-0000-000000000001','Alpha Consulting','12345678900011', ARRAY['Consulting','IT'], '10 rue A, Paris','FR','https://alpha.example'),
  ('00000000-0000-0000-0000-000000000002','Beta IT','98765432100022', ARRAY['IT'], '20 rue B, Lyon','FR','https://beta.example'),
  ('00000000-0000-0000-0000-000000000003','Gamma Formation',NULL, ARRAY['Formation'], '30 rue C, Marseille','FR','https://gamma.example')
ON CONFLICT DO NOTHING;

-- Users (Auth)
\connect auth_db
INSERT INTO users (id, entreprise_id, email, password_hash, role, prenom, nom, langues, tags, preferences)
VALUES
  ('10000000-0000-0000-0000-000000000001','00000000-0000-0000-0000-000000000001','admin@alpha.example','$2a$10$abcdefghijklmnopqrstuv/abcdefghiJKLmnopqrstu', 'ENTREPRISE_ADMIN','Alice','Admin', ARRAY['fr','en'], ARRAY['sales'], '{"destinations":["FR","DE"],"themes":["conf"]}'),
  ('10000000-0000-0000-0000-000000000002','00000000-0000-0000-0000-000000000001','bob@alpha.example','$2a$10$abcdefghijklmnopqrstuv/abcdefghiJKLmnopqrstu', 'EMPLOYE','Bob','Business', ARRAY['fr','en'], ARRAY['data','cloud'], '{"destinations":["US"],"themes":["visite"]}'),
  ('10000000-0000-0000-0000-000000000003','00000000-0000-0000-0000-000000000002','carol@beta.example','$2a$10$abcdefghijklmnopqrstuv/abcdefghiJKLmnopqrstu', 'EMPLOYE','Carol','Consult', ARRAY['en','de'], ARRAY['security'], '{"destinations":["DE"],"themes":["conf"]}')
ON CONFLICT DO NOTHING;

-- Employés
\connect employe_db
INSERT INTO employes (id, entreprise_id, email, prenom, nom, langues, tags, preferences)
VALUES
  ('10000000-0000-0000-0000-000000000002','00000000-0000-0000-0000-000000000001','bob@alpha.example','Bob','Business', ARRAY['fr','en'], ARRAY['data','cloud'], '{"destinations":["US"],"themes":["visite"]}'),
  ('10000000-0000-0000-0000-000000000003','00000000-0000-0000-0000-000000000002','carol@beta.example','Carol','Consult', ARRAY['en','de'], ARRAY['security'], '{"destinations":["DE"],"themes":["conf"]}')
ON CONFLICT DO NOTHING;

-- Voyages
\connect voyage_db
INSERT INTO voyages (id, entreprise_id, employe_id, destination_pays, destination_ville, lat, lng, perimetre_km, objet, date_debut, date_fin, budget, notes)
VALUES
  ('20000000-0000-0000-0000-000000000001','00000000-0000-0000-0000-000000000001','10000000-0000-0000-0000-000000000002','FR','Paris',48.8566,2.3522,10,'CONFERENCE','2025-09-10','2025-09-13',2000,'Salon IA'),
  ('20000000-0000-0000-0000-000000000002','00000000-0000-0000-0000-000000000002','10000000-0000-0000-0000-000000000003','FR','Paris',48.8566,2.3522,8,'CONFERENCE','2025-09-11','2025-09-12',1500,'Conf sécurité'),
  ('20000000-0000-0000-0000-000000000003','00000000-0000-0000-0000-000000000001','10000000-0000-0000-0000-000000000002','DE','Berlin',52.52,13.405,15,'VISITE','2025-10-01','2025-10-03',1200,'Visite client')
ON CONFLICT DO NOTHING;

-- Matching embeddings mock
\connect matching_db
INSERT INTO voyage_embeddings (voyage_id, entreprise_id, objet, notes, langues, tags, embedding, destination_pays, destination_ville, lat, lng, perimetre_km, date_debut, date_fin)
VALUES
  ('20000000-0000-0000-0000-000000000001','00000000-0000-0000-0000-000000000001','CONFERENCE','Salon IA', ARRAY['fr','en'], ARRAY['data'], '[0.01,0.02,0.03,0.04,0.05,0.06,0.07,0.08,0.09,0.10,0.11,0.12,0.13,0.14,0.15,0.16,0.17,0.18,0.19,0.20,0.21,0.22,0.23,0.24,0.25,0.26,0.27,0.28,0.29,0.30,0.31,0.32,0.33,0.34,0.35,0.36,0.37,0.38,0.39,0.40,0.41,0.42,0.43,0.44,0.45,0.46,0.47,0.48,0.49,0.50,0.51,0.52,0.53,0.54,0.55,0.56,0.57,0.58,0.59,0.60,0.61,0.62,0.63,0.64,0.65,0.66,0.67,0.68,0.69,0.70,0.71,0.72,0.73,0.74,0.75,0.76,0.77,0.78,0.79,0.80,0.81,0.82,0.83,0.84,0.85,0.86,0.87,0.88,0.89,0.90,0.91,0.92,0.93,0.94,0.95,0.96,0.97,0.98,0.99,1.00,0.01,0.02,0.03,0.04,0.05,0.06,0.07,0.08,0.09,0.10,0.11,0.12,0.13,0.14,0.15,0.16,0.17,0.18,0.19,0.20,0.21,0.22,0.23,0.24,0.25,0.26,0.27,0.28,0.29,0.30,0.31,0.32,0.33,0.34,0.35,0.36,0.37,0.38,0.39,0.40,0.41,0.42,0.43,0.44,0.45,0.46,0.47,0.48,0.49,0.50,0.51,0.52,0.53,0.54,0.55,0.56,0.57,0.58,0.59,0.60,0.61,0.62,0.63,0.64,0.65,0.66,0.67,0.68,0.69,0.70,0.71,0.72,0.73,0.74,0.75,0.76,0.77,0.78,0.79,0.80,0.81,0.82,0.83,0.84,0.85,0.86,0.87,0.88,0.89,0.90,0.91,0.92,0.93,0.94,0.95,0.96,0.97,0.98,0.99,1.00,0.01,0.02,0.03,0.04,0.05,0.06,0.07,0.08,0.09,0.10,0.11,0.12,0.13,0.14,0.15,0.16,0.17,0.18,0.19,0.20,0.21,0.22,0.23,0.24,0.25,0.26,0.27,0.28,0.29,0.30,0.31,0.32,0.33,0.34,0.35,0.36,0.37,0.38,0.39,0.40,0.41,0.42,0.43,0.44,0.45,0.46,0.47,0.48,0.49,0.50,0.51,0.52,0.53,0.54,0.55,0.56,0.57,0.58,0.59,0.60,0.61,0.62,0.63,0.64,0.65,0.66,0.67,0.68,0.69,0.70,0.71,0.72,0.73,0.74,0.75,0.76,0.77,0.78,0.79,0.80,0.81,0.82,0.83,0.84,0.85,0.86,0.87,0.88,0.89,0.90,0.91,0.92,0.93,0.94,0.95,0.96,0.97,0.98,0.99,1.00,0.01,0.02,0.03,0.04]', 'FR','Paris',48.8566,2.3522,10,'2025-09-10','2025-09-13'),
  ('20000000-0000-0000-0000-000000000002','00000000-0000-0000-0000-000000000002','CONFERENCE','Conf sécurité', ARRAY['en','de'], ARRAY['security'], '[0.02,0.03,0.04,0.05,0.06,0.07,0.08,0.09,0.10,0.11,0.12,0.13,0.14,0.15,0.16,0.17,0.18,0.19,0.20,0.21,0.22,0.23,0.24,0.25,0.26,0.27,0.28,0.29,0.30,0.31,0.32,0.33,0.34,0.35,0.36,0.37,0.38,0.39,0.40,0.41,0.42,0.43,0.44,0.45,0.46,0.47,0.48,0.49,0.50,0.51,0.52,0.53,0.54,0.55,0.56,0.57,0.58,0.59,0.60,0.61,0.62,0.63,0.64,0.65,0.66,0.67,0.68,0.69,0.70,0.71,0.72,0.73,0.74,0.75,0.76,0.77,0.78,0.79,0.80,0.81,0.82,0.83,0.84,0.85,0.86,0.87,0.88,0.89,0.90,0.91,0.92,0.93,0.94,0.95,0.96,0.97,0.98,0.99,1.00,0.01]', 'FR','Paris',48.8566,2.3522,8,'2025-09-11','2025-09-12')
ON CONFLICT DO NOTHING;

-- Forum
\connect forum_db
INSERT INTO posts (id, auteur_id, entreprise_id, titre, contenu) VALUES
  ('30000000-0000-0000-0000-000000000001','10000000-0000-0000-0000-000000000002','00000000-0000-0000-0000-000000000001','Retour de salon','Très bon salon IA à Paris.'),
  ('30000000-0000-0000-0000-000000000002','10000000-0000-0000-0000-000000000003','00000000-0000-0000-0000-000000000002','Sécurité à la conf','Notes sur la conf sécurité.');

INSERT INTO comments (id, post_id, auteur_id, contenu) VALUES
  ('31000000-0000-0000-0000-000000000001','30000000-0000-0000-0000-000000000001','10000000-0000-0000-0000-000000000002','Merci pour le partage');

INSERT INTO reactions (id, post_id, user_id, type) VALUES
  ('32000000-0000-0000-0000-000000000001','30000000-0000-0000-0000-000000000001','10000000-0000-0000-0000-000000000003','LIKE')
ON CONFLICT DO NOTHING;
