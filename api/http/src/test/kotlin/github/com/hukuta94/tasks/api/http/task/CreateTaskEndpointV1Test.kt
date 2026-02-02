package github.com.hukuta94.tasks.api.http.task

import github.com.hukuta94.tasks.api.http.API_V1_TASKS
import github.com.hukuta94.tasks.api.http.jsonMapper
import github.com.hukuta94.tasks.core.application.usecase.team.CreateTaskUseCase
import github.com.hukuta94.tasks.core.domain.notEmptyLimitedString
import github.com.hukuta94.tasks.core.domain.taskId
import github.com.hukuta94.tasks.core.domain.teamId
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
import org.springframework.test.web.servlet.post

@WebMvcTest
@ContextConfiguration(classes = [CreateTaskEndpointV1Test.TestConfiguration::class])
class CreateTaskEndpointV1Test {

    @Configuration
    open class TestConfiguration {
        @Bean
        open fun useCase() = mockk<CreateTaskUseCase>()

        @Bean
        open fun endpoint(useCase: CreateTaskUseCase) = CreateTaskEndpointV1(useCase)
    }

    @Autowired
    lateinit var mockMvc: MockMvc

    @Autowired
    lateinit var useCase: CreateTaskUseCase

    @Test
    fun `validation errors`() {
        val expectedErrorMessage = "Must be not empty and not too long"

        mockMvc.post(API_V1_TASKS) {
            contentType = MediaType.APPLICATION_JSON
            content = jsonMapper.writeValueAsString(invalidCreateTaskRequest())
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
    fun `new task is created successfully`() {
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
            content {
                contentType(MediaType.APPLICATION_JSON)
                status { isOk() }
                content {
                    jsonPath("$.taskId") { value(taskId.value.toString()) }
                }
            }
        }
    }
}
