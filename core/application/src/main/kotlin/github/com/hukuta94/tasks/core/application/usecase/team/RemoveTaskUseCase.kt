package github.com.hukuta94.tasks.core.application.usecase.team

import arrow.core.Either
import arrow.core.raise.either
import arrow.core.raise.ensureNotNull
import github.com.hukuta94.tasks.core.application.port.team.FindTeamByTaskId
import github.com.hukuta94.tasks.core.application.port.team.SaveTeam
import github.com.hukuta94.tasks.core.application.usecase.UseCase
import github.com.hukuta94.tasks.core.domain.team.RemoveTaskError
import github.com.hukuta94.tasks.core.domain.team.TaskId

class RemoveTaskUseCase(
    private val findTeam: FindTeamByTaskId,
    private val saveTeam: SaveTeam,
) : UseCase {
    operator fun invoke(
        taskId: TaskId,
    ): Either<RemoveTaskUseCaseError, Unit> = either {
        val team = findTeam(taskId)
        ensureNotNull(team) {
            RemoveTaskUseCaseError.TeamNotFound
        }
        team.removeTask(taskId).mapLeft { domainError ->
            when (domainError) {
                RemoveTaskError.TaskNotFound -> RemoveTaskUseCaseError.TaskNotFound
            }
        }.bind()

        saveTeam(team)
    }
}

sealed interface RemoveTaskUseCaseError {
    object TeamNotFound : RemoveTaskUseCaseError
    object TaskNotFound : RemoveTaskUseCaseError
}
