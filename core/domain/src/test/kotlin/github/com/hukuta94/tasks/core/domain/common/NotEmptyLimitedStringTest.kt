package github.com.hukuta94.tasks.core.domain.common

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

import arrow.core.Either
import io.kotest.assertions.arrow.core.shouldBeRight

class NotEmptyLimitedStringTest : StringSpec({

    "creates value object for valid non-empty string" {
        val result = NotEmptyLimitedString.from("hello")

        result.shouldBeRight().value shouldBe "hello"
    }

    "trims input string before validation" {
        val result = NotEmptyLimitedString.from("   hello   ")

        result.shouldBeRight().value shouldBe "hello"
    }

    "returns error for empty string" {
        val result = NotEmptyLimitedString.from("")

        result shouldBe Either.Left(StringValueError.EmptyString)
    }

    "returns error for string with only spaces" {
        val result = NotEmptyLimitedString.from("     ")

        result shouldBe Either.Left(StringValueError.EmptyString)
    }

    "returns error when trimmed string is empty" {
        val result = NotEmptyLimitedString.from("  \n\t  ")

        result shouldBe Either.Left(StringValueError.EmptyString)
    }

    "allows string with length exactly min length" {
        val result = NotEmptyLimitedString.from("a")

        result.shouldBeRight().value shouldBe "a"
    }

    "allows string with length exactly max length" {
        val value = "a".repeat(256)
        val result = NotEmptyLimitedString.from(value)

        result.shouldBeRight().value shouldBe value
    }

    "returns error when string length exceeds max length" {
        val value = "a".repeat(257)
        val result = NotEmptyLimitedString.from(value)

        result shouldBe Either.Left(StringValueError.TooLongString)
    }

    "validates length after trimming" {
        val value = " ".repeat(10) + "a".repeat(256) + " ".repeat(10)
        val result = NotEmptyLimitedString.from(value)

        result.shouldBeRight().value.length shouldBe 256
    }

    "stores trimmed value, not original input" {
        val result = NotEmptyLimitedString.from("   test value   ")

        result.shouldBeRight().value shouldBe "test value"
    }
})
