package github.com.hukuta94.tasks.infrastructure.persistence.postgresql

import github.com.hukuta94.tasks.core.application.port.team.FindTaskById
import github.com.hukuta94.tasks.core.application.port.team.FindTeamById
import github.com.hukuta94.tasks.core.application.port.team.SaveTeam
import github.com.hukuta94.tasks.core.application.port.team.UpdateTaskNameDescription
import github.com.hukuta94.tasks.core.domain.team.Task
import github.com.hukuta94.tasks.core.domain.team.TaskId
import github.com.hukuta94.tasks.core.domain.team.Team
import github.com.hukuta94.tasks.core.domain.team.TeamId
import github.com.hukuta94.tasks.core.domain.teamWithTasks
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate
import java.util.UUID

class PostgresqlTestContext(
    private val jdbcTemplate: NamedParameterJdbcTemplate,
    private val saveTeam: SaveTeam,
    private val findTeamById: FindTeamById,
    private val findTaskById: FindTaskById,
    private val updateTaskNameDescription: UpdateTaskNameDescription,
) {
    fun addTeam(taskCount: Int = 1): Team {
        val team = teamWithTasks(taskCount)
        saveTeam(team)
        return findTeamById(team.id) ?: error("team with id $team not found")
    }

    fun findTeam(id: TeamId) = findTeamById(id)

    fun updateTeam(team: Team) = saveTeam(team)

    fun findTask(id: TaskId) = findTaskById(id)

    fun updateTask(task: Task) = updateTaskNameDescription(task)

    fun increaseTeamVersion(id: UUID) {
        jdbcTemplate.update(
            "UPDATE tasks.teams SET version = version + 1 WHERE id = :id",
            mapOf("id" to id)
        )
    }

    fun clearAllTables() {
        jdbcTemplate.jdbcTemplate.update("TRUNCATE TABLE tasks.tasks CASCADE")
        jdbcTemplate.jdbcTemplate.update("TRUNCATE TABLE tasks.teams CASCADE")
    }
}
