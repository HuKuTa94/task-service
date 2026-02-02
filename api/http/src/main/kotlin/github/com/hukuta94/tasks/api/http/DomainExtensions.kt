package github.com.hukuta94.tasks.api.http

import github.com.hukuta94.tasks.core.domain.team.TaskId
import github.com.hukuta94.tasks.core.domain.team.TeamId
import java.util.UUID

fun UUID.toDomainTeamId() = TeamId(this)

fun UUID.toDomainTaskId() = TaskId(this)
