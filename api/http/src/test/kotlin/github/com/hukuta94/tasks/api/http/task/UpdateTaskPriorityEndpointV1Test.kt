package github.com.hukuta94.tasks.api.http.task

import arrow.core.left
import arrow.core.right
import github.com.hukuta94.tasks.api.http.API_V1_TASK_UPDATE_PRIORITY
import github.com.hukuta94.tasks.api.http.jsonMapper
import github.com.hukuta94.tasks.core.application.usecase.team.UpdateTaskPriorityUseCase
import github.com.hukuta94.tasks.core.application.usecase.team.UpdateTaskPriorityUseCaseError
import github.com.hukuta94.tasks.core.domain.priority
import github.com.hukuta94.tasks.core.domain.taskId
import io.kotest.core.spec.style.StringSpec
import io.mockk.every
import io.mockk.mockk
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity.ok
import org.springframework.http.ResponseEntity.unprocessableEntity
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.patch
import org.springframework.test.web.servlet.setup.MockMvcBuilders

@WebMvcTest(UpdateTaskPriorityEndpointV1::class)
class UpdateTaskPriorityEndpointV1Test : StringSpec({

    lateinit var useCase: UpdateTaskPriorityUseCase
    lateinit var mockMvc: MockMvc

    beforeTest {
        useCase = mockk()
        mockMvc = MockMvcBuilders
            .standaloneSetup(UpdateTaskPriorityEndpointV1(useCase))
            .build()
    }

    "validation error when priority is negative" {
        val taskId = taskId()
        val expectedErrorMessage = "Must be positive and greater than zero"

        mockMvc.patch(API_V1_TASK_UPDATE_PRIORITY, taskId.value) {
            contentType = MediaType.APPLICATION_JSON
            content = jsonMapper.writeValueAsString(updateTaskPriorityRequest(-1))
        }.andExpect {
            status { isBadRequest() }
            content {
                contentType(MediaType.APPLICATION_JSON)
                jsonPath("$.type") { value("BAD_REQUEST") }
                jsonPath("$.errors.length()") { value(1) }
                jsonPath("$.errors[0].field") { value("priority") }
                jsonPath("$.errors[0].message") { value(expectedErrorMessage) }
            }
        }
    }

    "validation error when priority is zero" {
        val taskId = taskId()
        val expectedErrorMessage = "Must be positive and greater than zero"

        mockMvc.patch(API_V1_TASK_UPDATE_PRIORITY, taskId.value) {
            contentType = MediaType.APPLICATION_JSON
            content = jsonMapper.writeValueAsString(updateTaskPriorityRequest(0))
        }.andExpect {
            status { isBadRequest() }
            content {
                contentType(MediaType.APPLICATION_JSON)
                jsonPath("$.type") { value("BAD_REQUEST") }
                jsonPath("$.errors.length()") { value(1) }
                jsonPath("$.errors[0].field") { value("priority") }
                jsonPath("$.errors[0].message") { value(expectedErrorMessage) }
            }
        }
    }

    "business error when priority is out of bound" {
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
            status { unprocessableEntity() }
            content {
                contentType(MediaType.APPLICATION_JSON)
                jsonPath("$.error") {
                    value(UpdateTaskPriorityRestError.PRIORITY_IS_OUT_OF_BOUNDS.name)
                }
            }
        }
    }

    "task is not found" {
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
            status { isNotFound() }
        }
    }

    "succeed when task exists and priority is valid" {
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
            status { ok() }
        }
    }
})
