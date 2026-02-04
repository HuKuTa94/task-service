package github.com.hukuta94.tasks.infrastructure.persistence.postgresql.team

import arrow.core.getOrElse
import github.com.hukuta94.tasks.core.domain.common.NotEmptyLimitedString
import github.com.hukuta94.tasks.core.domain.team.Priority
import github.com.hukuta94.tasks.core.domain.team.Task
import github.com.hukuta94.tasks.core.domain.team.TaskId
import java.sql.ResultSet
import org.springframework.jdbc.core.RowMapper
import java.util.UUID

class TaskRowMapper : RowMapper<Task> {

    override fun mapRow(rs: ResultSet, rowNum: Int) = mapRow(
        rs,
        ID,
        NAME,
        DESCRIPTION,
        PRIORITY,
    )

    fun mapRow(
        rs: ResultSet,
        id: String,
        name: String,
        description: String,
        priority: String,
    ) = Task(
        id = rs.getObject(id, UUID::class.java)?.let {
            TaskId(it)
        } ?: error("Task ID restoring error: null"),

        name = rs.getString(name)?.let {
            NotEmptyLimitedString.from(it).getOrElse { error ->
                error("Task name restoring error: $error")
            }
        } ?: error("Task name restoring error: null"),

        description = rs.getString(description)?.let {
            NotEmptyLimitedString.from(it).getOrElse { error ->
                error("Task description restoring error: $error")
            }
        } ?: error("Task description restoring error: null"),

        priority = rs.getInt(priority).let {
            Priority.from(it).getOrElse { error ->
                error("Task priority restoring error: $error")
            }
        },
    )

    companion object {
        private const val ID = "id"
        private const val NAME = "name"
        private const val DESCRIPTION = "description"
        private const val PRIORITY = "priority"
    }
}
