package github.com.hukuta94.tasks.api.http.task

import arrow.core.left
import arrow.core.right
import github.com.hukuta94.tasks.api.http.API_V1_TASK_BY_ID
import github.com.hukuta94.tasks.core.application.usecase.team.RemoveTaskUseCase
import github.com.hukuta94.tasks.core.application.usecase.team.RemoveTaskUseCaseError
import github.com.hukuta94.tasks.core.domain.taskId
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.MediaType
import org.springframework.test.context.ContextConfiguration
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.delete

@WebMvcTest
@ContextConfiguration(classes = [DeleteTaskEndpointV1Test.TestConfiguration::class])
class DeleteTaskEndpointV1Test {

    @Configuration
    open class TestConfiguration {
        @Bean
        open fun useCase() = mockk<RemoveTaskUseCase>()

        @Bean
        open fun endpoint(useCase: RemoveTaskUseCase) = DeleteTaskEndpointV1(useCase)
    }

    @Autowired
    lateinit var mockMvc: MockMvc

    @Autowired
    lateinit var useCase: RemoveTaskUseCase

    @Test
    fun `not found when team does not exist`() {
        val taskId = taskId()

        every {
            useCase(taskId)
        } returns RemoveTaskUseCaseError.TeamNotFound.left()

        mockMvc.delete(API_V1_TASK_BY_ID, taskId.value) {
            contentType = MediaType.APPLICATION_JSON
        }.andExpect {
            content {
                status { isNotFound() }
            }
        }
    }

    @Test
    fun `not found when task does not exist`() {
        val taskId = taskId()

        every {
            useCase(taskId)
        } returns RemoveTaskUseCaseError.TeamNotFound.left()

        mockMvc.delete(API_V1_TASK_BY_ID, taskId.value) {
            contentType = MediaType.APPLICATION_JSON
        }.andExpect {
            content {
                status { isNotFound() }
            }
        }
    }

    @Test
    fun `deleted when task exists`() {
        val taskId = taskId()

        every {
            useCase(taskId)
        } returns Unit.right()

        mockMvc.delete(API_V1_TASK_BY_ID, taskId.value) {
            contentType = MediaType.APPLICATION_JSON
        }.andExpect {
            content {
                status { isOk() }
            }
        }
    }
}
