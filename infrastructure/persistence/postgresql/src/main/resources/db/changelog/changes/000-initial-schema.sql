--liquibase formatted sql

--changeset schema:000-initial-schema
--comment: Create tasks schema
CREATE SCHEMA IF NOT EXISTS tasks;

--changeset schema:000-initial-schema-set-search-path
--comment: Set default search path to tasks schema
SET search_path TO tasks, public;

