package github.com.hukuta94.tasks.core.application.port.team

import github.com.hukuta94.tasks.core.domain.team.Task
import io.kotest.matchers.shouldBe

class MockUpdateTaskNameDescription() : UpdateTaskNameDescription {
    private var calls: Int = 0

    override fun invoke(task: Task) {
        calls++
    }

    fun verifyInvoked(expectedCalls: Int = 1) {
        calls shouldBe expectedCalls
    }
}
