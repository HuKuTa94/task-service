package github.com.hukuta94.tasks.api.http.task

import arrow.core.left
import arrow.core.right
import github.com.hukuta94.tasks.api.http.API_V1_TASK_BY_ID
import github.com.hukuta94.tasks.core.application.usecase.team.RemoveTaskUseCase
import github.com.hukuta94.tasks.core.application.usecase.team.RemoveTaskUseCaseError
import github.com.hukuta94.tasks.core.domain.taskId
import io.kotest.core.spec.style.StringSpec
import io.mockk.every
import io.mockk.mockk
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.delete
import org.springframework.test.web.servlet.setup.MockMvcBuilders

@WebMvcTest(DeleteTaskEndpointV1::class)
class DeleteTaskEndpointV1Test : StringSpec({

    lateinit var useCase: RemoveTaskUseCase
    lateinit var mockMvc: MockMvc

    beforeTest {
        useCase = mockk()
        mockMvc = MockMvcBuilders
            .standaloneSetup(DeleteTaskEndpointV1(useCase))
            .build()
    }

    "not found when team does not exist" {
        val taskId = taskId()

        every {
            useCase(taskId)
        } returns RemoveTaskUseCaseError.TeamNotFound.left()

        mockMvc.delete(API_V1_TASK_BY_ID, taskId.value) {
            contentType = MediaType.APPLICATION_JSON
        }.andExpect {
            status { isNotFound() }
        }
    }

    "not found when task does not exist" {
        val taskId = taskId()

        every {
            useCase(taskId)
        } returns RemoveTaskUseCaseError.TaskNotFound.left()

        mockMvc.delete(API_V1_TASK_BY_ID, taskId.value) {
            contentType = MediaType.APPLICATION_JSON
        }.andExpect {
            status { isNotFound() }
        }
    }

    "deleted when task exists" {
        val taskId = taskId()

        every {
            useCase(taskId)
        } returns Unit.right()

        mockMvc.delete(API_V1_TASK_BY_ID, taskId.value) {
            contentType = MediaType.APPLICATION_JSON
        }.andExpect {
            status { isOk() }
        }
    }
})
