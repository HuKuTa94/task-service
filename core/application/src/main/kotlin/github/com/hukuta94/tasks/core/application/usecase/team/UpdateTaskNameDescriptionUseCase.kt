package github.com.hukuta94.tasks.core.application.usecase.team

import arrow.core.Either
import arrow.core.raise.either
import arrow.core.raise.ensureNotNull
import github.com.hukuta94.tasks.core.application.port.team.FindTaskById
import github.com.hukuta94.tasks.core.application.port.team.UpdateTaskNameDescription
import github.com.hukuta94.tasks.core.application.usecase.UseCase
import github.com.hukuta94.tasks.core.domain.common.NotEmptyLimitedString
import github.com.hukuta94.tasks.core.domain.team.TaskId

class UpdateTaskNameDescriptionUseCase(
    private val findTask: FindTaskById,
    private val updateTask: UpdateTaskNameDescription,
) : UseCase {
    operator fun invoke(
        taskId: TaskId,
        name: NotEmptyLimitedString?,
        description: NotEmptyLimitedString?,
    ): Either<UpdateTaskNameDescriptionUseCaseError, Unit> = either {
        val task = findTask(taskId)
        ensureNotNull(task) {
            UpdateTaskNameDescriptionUseCaseError.TaskNotFound
        }
        task.update(name, description)
        updateTask(task)
    }
}

sealed interface UpdateTaskNameDescriptionUseCaseError {
    object TaskNotFound : UpdateTaskNameDescriptionUseCaseError
}
