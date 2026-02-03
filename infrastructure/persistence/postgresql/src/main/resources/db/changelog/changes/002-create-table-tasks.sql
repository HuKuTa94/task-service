--liquibase formatted sql

--changeset tasks:002-create-table-tasks
--comment: Create tasks table for Team aggregate
CREATE TABLE IF NOT EXISTS tasks.tasks (
    id UUID PRIMARY KEY,
    team_id UUID NOT NULL,
    name VARCHAR(256) NOT NULL,
    description VARCHAR(256) NOT NULL,
    priority INTEGER NOT NULL
);

--changeset tasks:002-create-table-tasks-indexes
--comment: Create indexes for tasks table
CREATE INDEX IF NOT EXISTS idx_tasks_id ON tasks.tasks(id);
CREATE INDEX IF NOT EXISTS idx_team_id ON tasks.tasks(team_id);

--changeset tasks:002-create-table-tasks-fk
--comment: Add foreign key constraint from tasks.team_id to team.id
ALTER TABLE tasks.tasks
    ADD CONSTRAINT fk_team_id
    FOREIGN KEY (team_id)
    REFERENCES tasks.teams(id)
    ON DELETE RESTRICT;
