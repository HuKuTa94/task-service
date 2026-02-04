package github.com.hukuta94.tasks.api.http.task

import github.com.hukuta94.tasks.api.http.API_V1_TASK_BY_ID
import github.com.hukuta94.tasks.api.http.TASKS
import github.com.hukuta94.tasks.api.http.notFound
import github.com.hukuta94.tasks.api.http.toDomainTaskId
import github.com.hukuta94.tasks.core.application.query.task.GetTaskByIdQuery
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
class GetTaskByIdEndpointV1(
    private val query: GetTaskByIdQuery,
) {
    @Operation(
        summary = "Get task by ID",
        tags = [TASKS],
        operationId = "getTask"
    )
    @ApiResponses(
        value = [
            ApiResponse(
                responseCode = "200",
                description = "Task details",
                content = [
                    Content(
                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                        schema = Schema(implementation = GetTaskByIdResponse::class)
                    ),
                ],
            ),
            ApiResponse(
                responseCode = "400",
                description = "Bad request",
                content = [
                    Content(
                        mediaType = MediaType.APPLICATION_JSON_VALUE
                    ),
                ],
            ),
            ApiResponse(
                responseCode = "404",
                description = "Task not found"
            ),
        ]
    )
    @GetMapping(API_V1_TASK_BY_ID)
    fun invoke(@PathVariable taskId: UUID): ResponseEntity<*> =
        query(taskId.toDomainTaskId())
            ?.toResponse()
            ?: notFound()
}

data class GetTaskByIdResponse(
    @field:Schema(description = "Task ID") val taskId: UUID,
    @field:Schema(description = "Team ID") val teamId: UUID,
    @field:Schema(description = "Name") val name: String,
    @field:Schema(description = "Description") val description: String,
    @field:Schema(description = "Priority") val priority: Int,
)

private fun TaskResponse.toResponse() = ok(
        GetTaskByIdResponse(
            taskId = id,
            teamId = teamId,
            name = name,
            description = description,
            priority = priority,
        )
    )
