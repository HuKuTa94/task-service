package github.com.hukuta94.tasks.core.application.port.team

import github.com.hukuta94.tasks.core.domain.team.Team
import github.com.hukuta94.tasks.core.domain.team.TeamId
import io.kotest.matchers.shouldBe

class MockFindTeamById(
    private val result: Team?,
) : FindTeamById {
    private var calls: Int = 0
    private var lastCapturedTeamId: TeamId? = null

    override fun invoke(teamId: TeamId): Team? {
        calls++
        lastCapturedTeamId = teamId
        return result
    }

    fun verifyInvoked(teamId: TeamId, expectedCalls: Int = 1) {
        calls shouldBe expectedCalls
        teamId shouldBe lastCapturedTeamId
    }
}
