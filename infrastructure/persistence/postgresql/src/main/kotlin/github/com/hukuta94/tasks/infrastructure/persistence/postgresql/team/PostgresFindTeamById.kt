package github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team

import github.com.hukuta94.tasks.core.application.port.team.FindTeamById
import github.com.hukuta94.tasks.core.domain.common.Version
import github.com.hukuta94.tasks.core.domain.team.Task
import github.com.hukuta94.tasks.core.domain.team.Team
import github.com.hukuta94.tasks.core.domain.team.TeamId
import github.com.hukuta94.tasks.infrastructure.persistence.postgresql.common.VersionResultSetExtractor
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate

class PostgresFindTeamById(
    private val taskRm: TaskRowMapper,
    private val versionRse: VersionResultSetExtractor,
    private val jdbcTemplate: NamedParameterJdbcTemplate,
) : FindTeamById {

    override fun invoke(teamId: TeamId): Team? {
        val version = findTeamVersion(teamId) ?: return null
        val tasks = findTasks(teamId)

        return Team(
            id = teamId,
            version = version,
            _tasks = tasks,
        )
    }

    private fun findTeamVersion(teamId: TeamId): Version? {
        val params = mapOf("teamId" to teamId.value)

        return jdbcTemplate.query(
            SQL_TEAM,
            params,
            versionRse,
        )
    }

    private fun findTasks(teamId: TeamId): MutableList<Task> {
        val params = mapOf("teamId" to teamId.value)

        return jdbcTemplate.query(
            SQL_TASKS,
            params,
            taskRm,
        ).toMutableList()
    }

    companion object {
        private const val SQL_TEAM =
            """
            SELECT version
            FROM tasks.teams
            WHERE id = :teamId
            """

        private const val SQL_TASKS =
            """
            SELECT id, name, description, priority
            FROM tasks.tasks
            WHERE team_id = :teamId
            """
    }
}
