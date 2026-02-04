package github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team

import github.com.hukuta94.tasks.core.application.port.team.SaveTeam
import github.com.hukuta94.tasks.core.domain.team.Team
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.OptimisticLockException
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate
import org.springframework.transaction.support.TransactionTemplate

class PostgresSaveTeam(
    private val jdbcTemplate: NamedParameterJdbcTemplate,
    private val transactionTemplate: TransactionTemplate,
) : SaveTeam {

    override fun invoke(team: Team) {
        if (!team.changed) return

        transactionTemplate.executeWithoutResult {
            upsertTeam(team)
            upsertTasks(team)
            deleteRemovedTasks(team)
        }
    }

    private fun upsertTeam(team: Team) {
        val params = mapOf(
            "id" to team.id.value,
            "version" to team.version.value,
            "previousVersion" to team.version.previous().value
        )

        val updated = jdbcTemplate.update(SQL_UPSERT_TEAM, params)
        if (updated == 0) {
            throw OptimisticLockException("Team ${team.id.value} version conflict")
        }
    }

    private fun upsertTasks(team: Team) {
        if (team.tasks.isEmpty()) return

        val batchParams = team.tasks.map { task ->
            mapOf(
                "id" to task.id.value,
                "teamId" to team.id.value,
                "name" to task.name.value,
                "description" to task.description.value,
                "priority" to task.priority.value
            )
        }.toTypedArray()

        jdbcTemplate.batchUpdate(SQL_UPSERT_TASK, batchParams)
    }

    private fun deleteRemovedTasks(team: Team) {
        val ids = team.tasks.map { it.id.value }

        val sql =
            if (ids.isEmpty()) {
                """
                DELETE FROM tasks.tasks
                WHERE team_id = :teamId
            """.trimIndent()
            } else {
                """
                DELETE FROM tasks.tasks
                WHERE team_id = :teamId AND id NOT IN (:ids)
            """.trimIndent()
            }

        val params = mutableMapOf<String, Any>(
            "teamId" to team.id.value
        )

        if (ids.isNotEmpty()) {
            params["ids"] = ids
        }

        jdbcTemplate.update(
            sql,
            mapOf(
                "ids" to ids,
                "teamId" to team.id.value,
                "idsEmpty" to ids.isEmpty(),
            )
        )
    }

    companion object {
        private val SQL_UPSERT_TEAM = """
            INSERT INTO tasks.teams (id, version)
            VALUES (:id, :version)
            ON CONFLICT (id) DO UPDATE
            SET version = EXCLUDED.version
            WHERE tasks.teams.version = :previousVersion
        """.trimIndent()

        private val SQL_UPSERT_TASK = """
            INSERT INTO tasks.tasks (
                id, team_id,
                name, description,
                priority
            )
            VALUES (
                :id, :teamId,
                :name, :description,
                :priority
            )
            ON CONFLICT (id) DO UPDATE
            SET
                priority = EXCLUDED.priority
        """.trimIndent()
    }
}
