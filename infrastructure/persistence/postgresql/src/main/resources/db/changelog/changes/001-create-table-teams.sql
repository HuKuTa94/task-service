--liquibase formatted sql

--changeset teams:001-create-table-teams
--comment: Create tasks table for Team aggregate
CREATE TABLE IF NOT EXISTS tasks.teams (
    id UUID PRIMARY KEY,
    version BIGINT NOT NULL
);

--changeset teams:001-create-table-teams-indexes
--comment: Create indexes for tasks table
CREATE INDEX IF NOT EXISTS idx_tasks_id ON tasks.teams(id);
