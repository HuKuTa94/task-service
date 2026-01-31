package github.com.hukuta94.tasks.core.domain.team

import github.com.hukuta94.tasks.core.domain.priority
import io.kotest.assertions.arrow.core.shouldBeLeft
import io.kotest.assertions.arrow.core.shouldBeRight
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class PriorityTest : StringSpec({

    "creates priority from positive value" {
        val result = Priority.from(5)

        result.shouldBeRight().value shouldBe 5
    }

    "returns error when value is zero" {
        val result = Priority.from(0)

        result shouldBeLeft PriorityError.ZeroOrNegativeValue
    }

    "returns error when value is negative" {
        val result = Priority.from(-10)

        result shouldBeLeft PriorityError.ZeroOrNegativeValue
    }

    "min returns priority with minimal value" {
        Priority.MIN.value shouldBe 1
    }

    "priority can be compared with another priority" {
        val priority1 = priority(1)
        val priority2 = priority(2)

        (priority1 < priority2) shouldBe true
        (priority2 > priority1) shouldBe true
        priority1.compareTo(priority2) shouldBe -1
    }

    "priority can be compared with another integer" {
        val priority = priority(5)

        (priority > 3) shouldBe true
        (priority < 10) shouldBe true
        priority.compareTo(5) shouldBe 0
    }
})
