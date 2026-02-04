package github.com.hukuta94.tasks.core.application.port.query.team

import github.com.hukuta94.tasks.core.application.query.task.GetTasksByTeamIdQuery
import github.com.hukuta94.tasks.core.application.query.task.TaskResponse
import github.com.hukuta94.tasks.core.domain.team.TaskId
import github.com.hukuta94.tasks.core.domain.team.TeamId
import io.kotest.matchers.shouldBe

class MockGetTaskByTeamIdQuery(
    private val result: List<TaskResponse>,
) : GetTasksByTeamIdQuery {
    private var calls: Int = 0
    private var lastCapturedTeamId: TeamId? = null

    override fun invoke(teamId: TeamId): List<TaskResponse> {
        calls++
        lastCapturedTeamId = teamId
        return result
    }

    fun verifyInvoked(taskId: TaskId, expectedCalls: Int = 1) {
        calls shouldBe expectedCalls
        taskId shouldBe lastCapturedTeamId
    }
}
