package github.com.hukuta94.tasks.core.application.port.team

import github.com.hukuta94.tasks.core.domain.team.Task
import github.com.hukuta94.tasks.core.domain.team.TaskId
import io.kotest.matchers.shouldBe

class MockFindTaskById(
    private val result: Task?,
) : FindTaskById {
    private var calls: Int = 0
    private var lastCapturedTaskId: TaskId? = null

    override fun invoke(taskId: TaskId): Task? {
        calls++
        lastCapturedTaskId = taskId
        return result
    }

    fun verifyInvoked(taskId: TaskId, expectedCalls: Int = 1) {
        calls shouldBe expectedCalls
        taskId shouldBe lastCapturedTaskId
    }
}
