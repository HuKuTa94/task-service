package github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team

import github.com.hukuta94.tasks.core.application.query.task.GetTasksByTeamIdQuery
import github.com.hukuta94.tasks.core.application.query.task.TaskResponse
import github.com.hukuta94.tasks.core.domain.team.TeamId
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate
import java.util.UUID

class PostgresGetTasksByTeamIdQuery(
    private val jdbcTemplate: NamedParameterJdbcTemplate,
) : GetTasksByTeamIdQuery {

    override fun invoke(teamId: TeamId): List<TaskResponse> {
        val params = mapOf("teamId" to teamId.value)

        return jdbcTemplate.query(SQL, params) { rs, _ ->
            TaskResponse(
                id = rs.getObject("id", UUID::class.java),
                teamId = rs.getObject("team_id", UUID::class.java),
                name = rs.getString("name"),
                description = rs.getString("description"),
                priority = rs.getInt("priority")
            )
        }
    }

    companion object {
        private val SQL = """
            SELECT
                id, team_id,
                name, description,
                priority
            FROM tasks.tasks
            WHERE team_id = :teamId
            ORDER BY priority
        """.trimIndent()
    }
}
