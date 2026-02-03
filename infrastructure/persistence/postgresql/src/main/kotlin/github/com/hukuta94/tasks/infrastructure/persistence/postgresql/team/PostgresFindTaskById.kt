package github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team

import github.com.hukuta94.tasks.core.application.port.team.FindTaskById
import github.com.hukuta94.tasks.core.domain.team.Task
import github.com.hukuta94.tasks.core.domain.team.TaskId
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate

class PostgresFindTaskById(
    private val taskRm: TaskRowMapper,
    private val jdbcTemplate: NamedParameterJdbcTemplate,
) : FindTaskById {

    override fun invoke(taskId: TaskId): Task? {
        val params = mapOf("taskId" to taskId.value)
        return jdbcTemplate.query(SQL, params, taskRm).firstOrNull()
    }

    companion object {
        private val SQL = """
            SELECT
                id,
                name,
                description,
                priority
            FROM tasks.tasks
            WHERE id = :taskId
        """.trimIndent()
    }
}
