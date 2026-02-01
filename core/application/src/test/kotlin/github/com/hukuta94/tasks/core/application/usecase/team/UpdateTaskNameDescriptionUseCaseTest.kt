package github.com.hukuta94.tasks.core.application.usecase.team

import arrow.core.Either
import github.com.hukuta94.tasks.core.application.port.team.MockFindTaskById
import github.com.hukuta94.tasks.core.application.port.team.MockUpdateTaskNameDescription
import github.com.hukuta94.tasks.core.domain.notEmptyLimitedString
import github.com.hukuta94.tasks.core.domain.task
import github.com.hukuta94.tasks.core.domain.taskId
import io.kotest.assertions.arrow.core.shouldBeRight
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class UpdateTaskNameDescriptionUseCaseTest : StringSpec({

    "fails task name/description update when it is not found" {
        val taskId = taskId()
        val taskName = notEmptyLimitedString()
        val taskDesc = notEmptyLimitedString()
        val findTask = MockFindTaskById(result = null)
        val saveTask = MockUpdateTaskNameDescription()
        val usecase = UpdateTaskNameDescriptionUseCase(
            findTask = findTask,
            updateTask = saveTask,
        )

        val result = usecase(
            taskId = taskId,
            name = taskName,
            description = taskDesc,
        )

        result shouldBe Either.Left(UpdateTaskNameDescriptionUseCaseError.TaskNotFound)
        findTask.verifyInvoked(taskId = taskId)
        saveTask.verifyInvoked(expectedCalls = 0)
    }

    "updates task name/description when it exists" {
        val task = task(
            name = notEmptyLimitedString("Old name"),
            description = notEmptyLimitedString("Old desc"),
        )
        val newName = notEmptyLimitedString("New name")
        val newDesc = notEmptyLimitedString("New desc")
        val findTask = MockFindTaskById(result = task)
        val saveTask = MockUpdateTaskNameDescription()
        val usecase = UpdateTaskNameDescriptionUseCase(
            findTask = findTask,
            updateTask = saveTask,
        )

        val result = usecase(
            taskId = task.id,
            name = newName,
            description = newDesc,
        )

        result.shouldBeRight()
        task.name shouldBe newName
        task.description shouldBe newDesc
        findTask.verifyInvoked(taskId = task.id)
        saveTask.verifyInvoked(expectedCalls = 1)
    }
})
