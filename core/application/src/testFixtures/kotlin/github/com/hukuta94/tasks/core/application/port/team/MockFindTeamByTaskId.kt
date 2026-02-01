package github.com.hukuta94.tasks.core.application.port.team

import github.com.hukuta94.tasks.core.domain.team.TaskId
import github.com.hukuta94.tasks.core.domain.team.Team
import io.kotest.matchers.shouldBe

class MockFindTeamByTaskId(
    private val result: Team?,
) : FindTeamByTaskId {
    private var calls: Int = 0
    private var lastCapturedTaskId: TaskId? = null

    override fun invoke(taskId: TaskId): Team? {
        calls++
        lastCapturedTaskId = taskId
        return result
    }

    fun verifyInvoked(taskId: TaskId, expectedCalls: Int = 1) {
        calls shouldBe expectedCalls
        taskId shouldBe lastCapturedTaskId
    }
}
