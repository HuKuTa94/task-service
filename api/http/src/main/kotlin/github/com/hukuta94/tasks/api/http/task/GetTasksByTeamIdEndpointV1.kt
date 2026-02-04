package github.com.hukuta94.tasks.api.http.task

import github.com.hukuta94.tasks.api.http.API_V1_TASKS_BY_TEAM_ID
import github.com.hukuta94.tasks.api.http.TASKS
import github.com.hukuta94.tasks.api.http.notFound
import github.com.hukuta94.tasks.api.http.toDomainTeamId
import github.com.hukuta94.tasks.core.application.query.task.GetTasksByTeamIdQuery
import github.com.hukuta94.tasks.core.application.query.task.TaskResponse
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.http.ResponseEntity.ok
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
class GetTasksByTeamIdEndpointV1(
    private val query: GetTasksByTeamIdQuery,
) {

    @Operation(
        summary = "Get tasks by team ID",
        tags = [TASKS],
        operationId = "getTasksByTeamId"
    )
    @ApiResponses(
        value = [
            ApiResponse(
                responseCode = "200",
                description = "List of team tasks",
                content = [
                    Content(
                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                        schema = Schema(implementation = GetTasksByTeamIdResponse::class)
                    )
                ]
            ),
            ApiResponse(
                responseCode = "400",
                description = "Bad request",
                content = [
                    Content(
                        mediaType = MediaType.APPLICATION_JSON_VALUE
                    )
                ]
            ),
        ]
    )
    @GetMapping(API_V1_TASKS_BY_TEAM_ID)
    fun invoke(@PathVariable teamId: UUID): ResponseEntity<*> {
        val result = query(teamId.toDomainTeamId())

        return if (result.isEmpty()) {
            notFound()
        } else {
            result.toResponse()
        }
    }
}

data class GetTasksByTeamIdResponse(
    @field:Schema(description = "Team ID") val teamId: UUID,
    @field:Schema(description = "Tasks") val tasks: List<TaskElementResponse>
)

data class TaskElementResponse(
    @field:Schema(description = "ID") val id: UUID,
    @field:Schema(description = "Name") val name: String,
    @field:Schema(description = "Description") val description: String,
    @field:Schema(description = "Priority") val priority: Int,
)

private fun List<TaskResponse>.toResponse() = ok(
    GetTasksByTeamIdResponse(
        teamId = first().teamId,
        tasks = map {
            TaskElementResponse(
                id = it.id,
                name = it.name,
                description = it.description,
                priority = it.priority,
            )
        }
    )
)
