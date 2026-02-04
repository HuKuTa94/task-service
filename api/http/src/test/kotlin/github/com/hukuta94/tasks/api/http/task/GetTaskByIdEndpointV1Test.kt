package github.com.hukuta94.tasks.api.http.task

import github.com.hukuta94.tasks.api.http.API_V1_TASK_BY_ID
import github.com.hukuta94.tasks.core.application.query.task.GetTaskByIdQuery
import github.com.hukuta94.tasks.core.application.query.task.TaskResponse
import github.com.hukuta94.tasks.core.domain.team.TaskId
import io.kotest.core.spec.style.StringSpec
import io.mockk.every
import io.mockk.mockk
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.setup.MockMvcBuilders
import java.util.UUID

@WebMvcTest(GetTaskByIdEndpointV1::class)
class GetTaskByIdEndpointV1Test : StringSpec({

    lateinit var query: GetTaskByIdQuery

    lateinit var mockMvc: MockMvc

    beforeTest {
        query = mockk()
        mockMvc = MockMvcBuilders
            .standaloneSetup(GetTaskByIdEndpointV1(query))
            .build()
    }

    "returns task when it exists" {
        val taskId = UUID.randomUUID()
        val teamId = UUID.randomUUID()
        val response = TaskResponse(
            id = taskId,
            teamId = teamId,
            name = "Test name",
            description = "Test description",
            priority = 3,
        )

        every {
            query(TaskId(taskId))
        } returns response

        mockMvc.get(API_V1_TASK_BY_ID, taskId) {
            contentType = MediaType.APPLICATION_JSON
        }.andExpect {
            status { isOk() }

            jsonPath("$.taskId") { value(response.id.toString()) }
            jsonPath("$.teamId") { value(response.teamId.toString()) }
            jsonPath("$.name") { value(response.name) }
            jsonPath("$.description") { value(response.description) }
            jsonPath("$.priority") { value(response.priority) }
        }
    }

    "returns 400 when taskId is invalid UUID" {
        mockMvc.get(API_V1_TASK_BY_ID.replace("{taskId}", "invalid-uuid"))
            .andExpect {
                status { isBadRequest() }
            }
    }

    "returns 404 when task not found" {
        val taskId = UUID.randomUUID()

        every {
            query(TaskId(taskId))
        } returns null

        mockMvc.get(API_V1_TASK_BY_ID, taskId)
            .andExpect {
                status { isNotFound() }
            }
    }
})
