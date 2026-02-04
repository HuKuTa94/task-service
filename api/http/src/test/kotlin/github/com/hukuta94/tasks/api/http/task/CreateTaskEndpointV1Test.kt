package github.com.hukuta94.tasks.api.http.task

import github.com.hukuta94.tasks.api.http.API_V1_TASKS
import github.com.hukuta94.tasks.api.http.jsonMapper
import github.com.hukuta94.tasks.core.application.usecase.team.CreateTaskUseCase
import github.com.hukuta94.tasks.core.domain.notEmptyLimitedString
import github.com.hukuta94.tasks.core.domain.taskId
import github.com.hukuta94.tasks.core.domain.teamId
import io.kotest.core.spec.style.StringSpec
import io.mockk.every
import io.mockk.mockk
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.post
import org.springframework.test.web.servlet.setup.MockMvcBuilders

@WebMvcTest(CreateTaskEndpointV1Test::class)
class CreateTaskEndpointV1Test : StringSpec({

    lateinit var useCase: CreateTaskUseCase
    lateinit var mockMvc: MockMvc

    beforeTest {
        useCase = mockk()
        mockMvc = MockMvcBuilders
            .standaloneSetup(CreateTaskEndpointV1(useCase))
            .build()
    }

    "validation errors" {
        val expectedErrorMessage = "Must be not empty and not too long"

        mockMvc.post(API_V1_TASKS) {
            contentType = MediaType.APPLICATION_JSON
            content = jsonMapper.writeValueAsString(invalidCreateTaskRequest())
        }.andExpect {
            status { isBadRequest() }
            content { contentType(MediaType.APPLICATION_JSON) }
            jsonPath("$.type") { value("BAD_REQUEST") }
            jsonPath("$.errors.length()") { value(2) }
            jsonPath("$.errors[0].field") { value("name") }
            jsonPath("$.errors[1].field") { value("description") }
            jsonPath("$.errors[0].message") { value(expectedErrorMessage) }
            jsonPath("$.errors[1].message") { value(expectedErrorMessage) }
        }
    }

    "new task is created successfully" {
        val taskId = taskId()
        val request = createTaskRequest()

        every {
            useCase(
                teamId = teamId(request.teamId),
                name = notEmptyLimitedString(request.name),
                description = notEmptyLimitedString(request.description),
            )
        } returns taskId

        mockMvc.post(API_V1_TASKS) {
            contentType = MediaType.APPLICATION_JSON
            content = jsonMapper.writeValueAsString(request)
        }.andExpect {
            status { isOk() }
            content { contentType(MediaType.APPLICATION_JSON) }
            jsonPath("$.taskId") { value(taskId.value.toString()) }
        }
    }
})
