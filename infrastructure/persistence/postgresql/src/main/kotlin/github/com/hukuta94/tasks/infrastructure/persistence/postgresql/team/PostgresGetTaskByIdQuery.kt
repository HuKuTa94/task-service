package github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team

import github.com.hukuta94.tasks.core.application.query.task.GetTaskByIdQuery
import github.com.hukuta94.tasks.core.application.query.task.TaskResponse
import github.com.hukuta94.tasks.core.domain.team.TaskId
import org.springframework.jdbc.core.ResultSetExtractor
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate
import java.util.UUID

class PostgresGetTaskByIdQuery(
    private val jdbcTemplate: NamedParameterJdbcTemplate,
) : GetTaskByIdQuery {

    override fun invoke(taskId: TaskId): TaskResponse? {
        val params = mapOf("taskId" to taskId.value)

        return jdbcTemplate.query(SQL, params, ResultSetExtractor { rs ->
            rs.takeIf { it.next() }?.let {
                TaskResponse(
                    id = it.getObject("id", UUID::class.java),
                    teamId = it.getObject("team_id", UUID::class.java),
                    name = it.getString("name"),
                    description = it.getString("description"),
                    priority = it.getInt("priority"),
                )
            }
        })
    }

    companion object {
        private val SQL = """
            SELECT
                id, team_id,
                name, description,
                priority
            FROM tasks.tasks
            WHERE id = :taskId
        """.trimIndent()
    }
}
