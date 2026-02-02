package github.com.hukuta94.tasks.api.http.task

import arrow.core.left
import arrow.core.right
import github.com.hukuta94.tasks.api.http.API_V1_TASK_BY_ID
import github.com.hukuta94.tasks.api.http.jsonMapper
import github.com.hukuta94.tasks.core.application.usecase.team.UpdateTaskNameDescriptionUseCase
import github.com.hukuta94.tasks.core.application.usecase.team.UpdateTaskNameDescriptionUseCaseError
import github.com.hukuta94.tasks.core.domain.notEmptyLimitedString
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
import org.springframework.test.context.ContextConfiguration
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.patch

@WebMvcTest
@ContextConfiguration(classes = [UpdateTaskNameDescriptionEndpointV1Test.TestConfiguration::class])
class UpdateTaskNameDescriptionEndpointV1Test {

    @Configuration
    open class TestConfiguration {
        @Bean
        open fun useCase() = mockk<UpdateTaskNameDescriptionUseCase>()

        @Bean
        open fun endpoint(useCase: UpdateTaskNameDescriptionUseCase) = UpdateTaskNameDescriptionEndpointV1(useCase)
    }

    @Autowired
    lateinit var mockMvc: MockMvc

    @Autowired
    lateinit var useCase: UpdateTaskNameDescriptionUseCase

    @Test
    fun `validation errors`() {
        val taskId = taskId()
        val expectedErrorMessage = "Must be not empty and not too long"

        mockMvc.patch(API_V1_TASK_BY_ID, taskId.value) {
            contentType = MediaType.APPLICATION_JSON
            content = jsonMapper.writeValueAsString(invalidUpdateTaskNameDescriptionRequest())
        }.andExpect {
            content {
                contentType(MediaType.APPLICATION_JSON)
                status { isBadRequest() }
                content {
                    jsonPath("$.type") { value("BAD_REQUEST") }
                    jsonPath("$.errors.length()") { value(2) }
                    jsonPath("$.errors[0].field") { value("name") }
                    jsonPath("$.errors[1].field") { value("description") }
                    jsonPath("$.errors[0].message") { value(expectedErrorMessage) }
                    jsonPath("$.errors[1].message") { value(expectedErrorMessage) }
                }
            }
        }
    }

    @Test
    fun `task is not found`() {
        val taskId = taskId()
        val request = updateTaskNameDescriptionRequest(
            name = "New Task Name",
            description = "New Task Description",
        )

        every {
            useCase(
                taskId = taskId,
                name = request.name?.let { notEmptyLimitedString(it) },
                description = request.description?.let { notEmptyLimitedString(it) },
            )
        } returns UpdateTaskNameDescriptionUseCaseError.TaskNotFound.left()

        mockMvc.patch(API_V1_TASK_BY_ID, taskId.value) {
            contentType = MediaType.APPLICATION_JSON
            content = jsonMapper.writeValueAsString(request)
        }.andExpect {
            content {
                status { isNotFound() }
            }
        }
    }

    @Test
    fun `succeed when request contains only name`() {
        val taskId = taskId()
        val request = updateTaskNameDescriptionRequest(
            name = "New Task Name",
            description = null,
        )

        every {
            useCase(
                taskId = taskId,
                name = request.name?.let { notEmptyLimitedString(it) },
                description = request.description?.let { notEmptyLimitedString(it) },
            )
        } returns Unit.right()

        mockMvc.patch(API_V1_TASK_BY_ID, taskId.value) {
            contentType = MediaType.APPLICATION_JSON
            content = jsonMapper.writeValueAsString(request)
        }.andExpect {
            content {
                status { ok() }
            }
        }
    }

    @Test
    fun `succeed when request contains only description`() {
        val taskId = taskId()
        val request = updateTaskNameDescriptionRequest(
            name = null,
            description = "New Task Description",
        )

        every {
            useCase(
                taskId = taskId,
                name = request.name?.let { notEmptyLimitedString(it) },
                description = request.description?.let { notEmptyLimitedString(it) },
            )
        } returns Unit.right()

        mockMvc.patch(API_V1_TASK_BY_ID, taskId.value) {
            contentType = MediaType.APPLICATION_JSON
            content = jsonMapper.writeValueAsString(request)
        }.andExpect {
            content {
                status { ok() }
            }
        }
    }

    @Test
    fun `not updates task when name and description are absent`() {
        val taskId = taskId()
        val request = updateTaskNameDescriptionRequest(
            name = null,
            description = null,
        )

        every {
            useCase(
                taskId = taskId,
                name = request.name?.let { notEmptyLimitedString(it) },
                description = request.description?.let { notEmptyLimitedString(it) },
            )
        } returns Unit.right()

        mockMvc.patch(API_V1_TASK_BY_ID, taskId.value) {
            contentType = MediaType.APPLICATION_JSON
            content = jsonMapper.writeValueAsString(request)
        }.andExpect {
            content {
                status { ok() }
            }
        }
    }

    @Test
    fun `succeed when request contains name and description`() {
        val taskId = taskId()
        val request = updateTaskNameDescriptionRequest(
            name = "New Task Name",
            description = "New Task Description",
        )

        every {
            useCase(
                taskId = taskId,
                name = request.name?.let { notEmptyLimitedString(it) },
                description = request.description?.let { notEmptyLimitedString(it) },
            )
        } returns Unit.right()

        mockMvc.patch(API_V1_TASK_BY_ID, taskId.value) {
            contentType = MediaType.APPLICATION_JSON
            content = jsonMapper.writeValueAsString(request)
        }.andExpect {
            content {
                status { ok() }
            }
        }
    }
}
