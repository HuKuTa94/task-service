package github.com.hukuta94.tasks.api.http.task

import github.com.hukuta94.tasks.api.http.API_V1_TASKS_BY_TEAM_ID
import github.com.hukuta94.tasks.api.http.notFound
import github.com.hukuta94.tasks.core.application.query.task.GetTasksByTeamIdQuery
import github.com.hukuta94.tasks.core.application.query.task.TaskResponse
import github.com.hukuta94.tasks.core.domain.team.TeamId
import io.kotest.core.spec.style.StringSpec
import io.mockk.every
import io.mockk.mockk
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.setup.MockMvcBuilders
import java.util.UUID

@WebMvcTest(GetTasksByTeamIdEndpointV1::class)
class GetTasksByTeamIdEndpointV1Test : StringSpec({

    lateinit var query: GetTasksByTeamIdQuery
    lateinit var mockMvc: MockMvc

    beforeTest {
        query = mockk()
        mockMvc = MockMvcBuilders
            .standaloneSetup(GetTasksByTeamIdEndpointV1(query))
            .build()
    }

    "returns tasks when they exist" {
        val teamId = UUID.randomUUID()

        val tasks = listOf(
            TaskResponse(
                id = UUID.randomUUID(),
                teamId = teamId,
                name = "Task 1",
                description = "Description 1",
                priority = 1
            ),
            TaskResponse(
                id = UUID.randomUUID(),
                teamId = teamId,
                name = "Task 2",
                description = "Description 2",
                priority = 2
            )
        )

        every {
            query(TeamId(teamId))
        } returns tasks

        mockMvc.get(API_V1_TASKS_BY_TEAM_ID, teamId) {
            contentType = MediaType.APPLICATION_JSON
        }.andExpect {
            status { isOk() }

            jsonPath("$.tasks.length()") { value(2) }
            jsonPath("$.tasks[0].id") { value(tasks[0].id.toString()) }
            jsonPath("$.tasks[0].name") { value(tasks[0].name) }
            jsonPath("$.tasks[0].description") { value(tasks[0].description) }
            jsonPath("$.tasks[0].priority") { value(tasks[0].priority) }
        }
    }

    "returns 404 when team has no tasks" {
        val teamId = UUID.randomUUID()

        every {
            query(TeamId(teamId))
        } returns emptyList()

        mockMvc.get(API_V1_TASKS_BY_TEAM_ID, teamId)
            .andExpect {
                status { notFound() }
            }
    }

    "returns 400 when teamId is invalid UUID" {
        mockMvc.get(API_V1_TASKS_BY_TEAM_ID.replace("{teamId}", "invalid-uuid"))
            .andExpect {
                status { isBadRequest() }
            }
    }
})
