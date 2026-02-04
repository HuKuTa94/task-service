package github.com.hukuta94.tasks.core.application.query.task

import java.util.UUID

data class TaskResponse(
    val id: UUID,
    val teamId: UUID,
    val name: String,
    val description: String,
    val priority: Int,
)
