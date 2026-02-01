package github.com.hukuta94.tasks.core.application.usecase.team

import arrow.core.Either
import arrow.core.raise.either
import arrow.core.raise.ensureNotNull
import github.com.hukuta94.tasks.core.application.port.team.FindTeamByTaskId
import github.com.hukuta94.tasks.core.application.port.team.SaveTeam
import github.com.hukuta94.tasks.core.application.usecase.UseCase
import github.com.hukuta94.tasks.core.domain.team.Priority
import github.com.hukuta94.tasks.core.domain.team.TaskId
import github.com.hukuta94.tasks.core.domain.team.UpdateTaskPriorityError

class UpdateTaskPriorityUseCase(
    private val findTeam: FindTeamByTaskId,
    private val saveTeam: SaveTeam,
): UseCase {
    operator fun invoke(
        taskId: TaskId,
        newPriority: Priority,
    ): Either<UpdateTaskPriorityUseCaseError, Unit> = either {
        val team = findTeam(taskId)
        ensureNotNull(team) {
            UpdateTaskPriorityUseCaseError.TaskNotFound
        }
        team.updateTaskPriority(taskId, newPriority).mapLeft { domainError ->
            when (domainError) {
                UpdateTaskPriorityError.TaskNotFound -> UpdateTaskPriorityUseCaseError.TaskNotFound
                UpdateTaskPriorityError.PriorityIsOutOfBound -> UpdateTaskPriorityUseCaseError.PriorityIsOutOfBound
            }
        }.bind()

        saveTeam(team)
    }
}

sealed interface UpdateTaskPriorityUseCaseError {
    object TaskNotFound : UpdateTaskPriorityUseCaseError
    object PriorityIsOutOfBound : UpdateTaskPriorityUseCaseError
}
