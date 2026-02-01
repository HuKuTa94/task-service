package github.com.hukuta94.tasks.core.application.port.team

import github.com.hukuta94.tasks.core.domain.team.Team
import io.kotest.matchers.shouldBe

class MockSaveTeam() : SaveTeam {
    private var calls: Int = 0

    override fun invoke(team: Team) {
        calls++
    }

    fun verifyInvoked(expectedCalls: Int = 1) {
        calls shouldBe expectedCalls
    }
}
