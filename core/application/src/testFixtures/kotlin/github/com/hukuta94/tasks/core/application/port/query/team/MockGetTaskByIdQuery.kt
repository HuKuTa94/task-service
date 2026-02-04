package github.com.hukuta94.tasks.core.application.port.query.team

import github.com.hukuta94.tasks.core.application.query.task.GetTaskByIdQuery
import github.com.hukuta94.tasks.core.application.query.task.TaskResponse
import github.com.hukuta94.tasks.core.domain.team.TaskId
import io.kotest.matchers.shouldBe

class MockGetTaskByIdQuery(
    private val result: TaskResponse?,
) : GetTaskByIdQuery {
    private var calls: Int = 0
    private var lastCapturedTaskId: TaskId? = null

    override fun invoke(taskId: TaskId): TaskResponse? {
        calls++
        lastCapturedTaskId = taskId
        return result
    }

    fun verifyInvoked(taskId: TaskId, expectedCalls: Int = 1) {
        calls shouldBe expectedCalls
        taskId shouldBe lastCapturedTaskId
    }
}
