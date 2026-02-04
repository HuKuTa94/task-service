package github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team

import github.com.hukuta94.tasks.core.application.port.team.FindTeamByTaskId
import github.com.hukuta94.tasks.core.domain.common.Version
import github.com.hukuta94.tasks.core.domain.team.Task
import github.com.hukuta94.tasks.core.domain.team.TaskId
import github.com.hukuta94.tasks.core.domain.team.Team
import github.com.hukuta94.tasks.core.domain.team.TeamId
import org.springframework.jdbc.core.ResultSetExtractor
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate
import java.util.UUID

class PostgresFindTeamByTaskId(
    private val jdbcTemplate: NamedParameterJdbcTemplate,
    private val taskRm: TaskRowMapper,
) : FindTeamByTaskId {

    override fun invoke(taskId: TaskId): Team? {
        val params = mapOf("taskId" to taskId.value)

        return jdbcTemplate.query(SQL, params, ResultSetExtractor { rs ->
            if (!rs.next()) return@ResultSetExtractor null

            val teamId = TeamId(rs.getObject("team_id", UUID::class.java))
            val version = Version(rs.getLong("team_version"))
            val tasks = mutableListOf<Task>()

            do {
                tasks.add(
                    taskRm.mapRow(
                        rs = rs,
                        id = "task_id",
                        name = "task_name",
                        description = "task_description",
                        priority = "task_priority",
                    )
                )
            } while (rs.next())

            Team(
                id = teamId,
                version = version,
                _tasks = tasks,
            )
        })
    }

    companion object {
        private val SQL =
            """
            SELECT
                tm.id           AS team_id,
                tm.version      AS team_version,
                tsk.id          AS task_id,
                tsk.name        AS task_name,
                tsk.description AS task_description,
                tsk.priority    AS task_priority
            FROM tasks.tasks t
            JOIN tasks.teams tm  ON tm.id = t.team_id
            JOIN tasks.tasks tsk ON tsk.team_id = t.team_id
            WHERE t.id = :taskId
            """.trimIndent()
    }
}
