CREATE SCHEMA IF NOT EXISTS healenium AUTHORIZATION healenium_user;

ALTER ROLE healenium_user SET search_path TO healenium;

GRANT USAGE ON SCHEMA healenium TO healenium_user;
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA healenium TO healenium_user;
