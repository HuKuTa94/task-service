package github.com.hukuta94.tasks.api.http.task

import arrow.core.left
import arrow.core.right
import github.com.hukuta94.tasks.api.http.API_V1_TASK_UPDATE_PRIORITY
import github.com.hukuta94.tasks.api.http.jsonMapper
import github.com.hukuta94.tasks.core.application.usecase.team.UpdateTaskPriorityUseCase
import github.com.hukuta94.tasks.core.application.usecase.team.UpdateTaskPriorityUseCaseError
import github.com.hukuta94.tasks.core.domain.priority
import github.com.hukuta94.tasks.core.domain.taskId
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity.ok
import org.springframework.http.ResponseEntity.unprocessableEntity
import org.springframework.test.context.ContextConfiguration
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.patch

@WebMvcTest
@ContextConfiguration(classes = [UpdateTaskPriorityEndpointV1Test.TestConfiguration::class])
class UpdateTaskPriorityEndpointV1Test {

    @Configuration
    open class TestConfiguration {
        @Bean
        open fun useCase() = mockk<UpdateTaskPriorityUseCase>()

        @Bean
        open fun endpoint(useCase: UpdateTaskPriorityUseCase) = UpdateTaskPriorityEndpointV1(useCase)
    }

    @Autowired
    lateinit var mockMvc: MockMvc

    @Autowired
    lateinit var useCase: UpdateTaskPriorityUseCase

    @Test
    fun `validation error when priority is negative`() {
        val taskId = taskId()
        val expectedErrorMessage = "Must be positive and greater than zero"

        mockMvc.patch(API_V1_TASK_UPDATE_PRIORITY, taskId.value) {
            contentType = MediaType.APPLICATION_JSON
            content = jsonMapper.writeValueAsString(updateTaskPriorityRequest(-1))
        }.andExpect {
            content {
                contentType(MediaType.APPLICATION_JSON)
                status { isBadRequest() }
                content {
                    jsonPath("$.type") { value("BAD_REQUEST") }
                    jsonPath("$.errors.length()") { value(1) }
                    jsonPath("$.errors[0].field") { value("priority") }
                    jsonPath("$.errors[0].message") { value(expectedErrorMessage) }
                }
            }
        }
    }

    @Test
    fun `validation error when priority is zero`() {
        val taskId = taskId()
        val expectedErrorMessage = "Must be positive and greater than zero"

        mockMvc.patch(API_V1_TASK_UPDATE_PRIORITY, taskId.value) {
            contentType = MediaType.APPLICATION_JSON
            content = jsonMapper.writeValueAsString(updateTaskPriorityRequest(0))
        }.andExpect {
            content {
                contentType(MediaType.APPLICATION_JSON)
                status { isBadRequest() }
                content {
                    jsonPath("$.type") { value("BAD_REQUEST") }
                    jsonPath("$.errors.length()") { value(1) }
                    jsonPath("$.errors[0].field") { value("priority") }
                    jsonPath("$.errors[0].message") { value(expectedErrorMessage) }
                }
            }
        }
    }

    @Test
    fun `business error when priority is out of bound`() {
        val taskId = taskId()
        val request = updateTaskPriorityRequest(50)

        every {
            useCase(
                taskId = taskId,
                priority = priority(request.priority)
            )
        } returns UpdateTaskPriorityUseCaseError.PriorityIsOutOfBound.left()

        mockMvc.patch(API_V1_TASK_UPDATE_PRIORITY, taskId.value) {
            contentType = MediaType.APPLICATION_JSON
            content = jsonMapper.writeValueAsString(request)
        }.andExpect {
            content {
                status { unprocessableEntity() }
                content {
                    contentType(MediaType.APPLICATION_JSON)
                    jsonPath("$.error") {
                        value(UpdateTaskPriorityRestError.PRIORITY_IS_OUT_OF_BOUNDS.name)
                    }
                }
            }
        }
    }

    @Test
    fun `task is not found`() {
        val taskId = taskId()
        val request = updateTaskPriorityRequest(2)

        every {
            useCase(
                taskId = taskId,
                priority = priority(request.priority)
            )
        } returns UpdateTaskPriorityUseCaseError.TaskNotFound.left()

        mockMvc.patch(API_V1_TASK_UPDATE_PRIORITY, taskId.value) {
            contentType = MediaType.APPLICATION_JSON
            content = jsonMapper.writeValueAsString(request)
        }.andExpect {
            content {
                status { isNotFound() }
            }
        }
    }

    @Test
    fun `succeed when task exists and priority is valid`() {
        val taskId = taskId()
        val request = updateTaskPriorityRequest(2)

        every {
            useCase(
                taskId = taskId,
                priority = priority(request.priority)
            )
        } returns Unit.right()

        mockMvc.patch(API_V1_TASK_UPDATE_PRIORITY, taskId.value) {
            contentType = MediaType.APPLICATION_JSON
            content = jsonMapper.writeValueAsString(request)
        }.andExpect {
            content {
                status { ok() }
            }
        }
    }
}
