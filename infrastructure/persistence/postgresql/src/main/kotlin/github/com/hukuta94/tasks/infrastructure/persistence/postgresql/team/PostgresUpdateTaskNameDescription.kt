package github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team

import github.com.hukuta94.tasks.core.application.port.team.UpdateTaskNameDescription
import github.com.hukuta94.tasks.core.domain.team.Task
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate

class PostgresUpdateTaskNameDescription(
    private val jdbcTemplate: NamedParameterJdbcTemplate,
) : UpdateTaskNameDescription {

    override fun invoke(task: Task) {
        val params = mapOf(
            "id" to task.id.value,
            "name" to task.name.value,
            "description" to task.description.value,
        )
        jdbcTemplate.update(SQL, params)
    }

    companion object {
        private val SQL = """
            UPDATE tasks.tasks
            SET
                name = :name,
                description = :description
            WHERE id = :id
        """.trimIndent()
    }
}
