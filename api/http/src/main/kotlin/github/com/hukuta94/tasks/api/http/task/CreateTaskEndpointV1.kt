package github.com.hukuta94.tasks.api.http.task

import arrow.core.Either.Companion.zipOrAccumulate
import github.com.hukuta94.tasks.api.http.API_V1_TASKS
import github.com.hukuta94.tasks.api.http.TASKS
import github.com.hukuta94.tasks.api.http.toDomainTeamId
import github.com.hukuta94.tasks.api.http.toInvalidParamsBadRequest
import github.com.hukuta94.tasks.api.http.validated
import github.com.hukuta94.tasks.core.application.usecase.team.CreateTaskUseCase
import github.com.hukuta94.tasks.core.domain.common.NotEmptyLimitedString
import github.com.hukuta94.tasks.core.domain.team.TaskId
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.http.ResponseEntity.ok
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
class CreateTaskEndpointV1(
    private val useCase: CreateTaskUseCase,
) {
    @Operation(
        summary = "Create a new task",
        tags = [TASKS],
        operationId = "createTask"
    )
    @ApiResponses(
        value = [
            ApiResponse(
                responseCode = "201",
                description = "Task was created successfully",
                content = [
                    Content(
                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                        schema = Schema(implementation = CreateTaskResponse::class)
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
        ]
    )
    @PostMapping(API_V1_TASKS)
    fun invoke(@RequestBody request: CreateTaskRequest): ResponseEntity<*> =
        validateRequest(request).fold(
            ifLeft = { errors -> errors.toInvalidParamsBadRequest() },
            ifRight = { (name, description) ->
                useCase(
                    teamId = request.teamId.toDomainTeamId(),
                    name = name,
                    description = description,
                ).toResponse()
            },
        )

    private fun validateRequest(request: CreateTaskRequest) =
        zipOrAccumulate(
            NotEmptyLimitedString.validated(request::name.name, request.name),
            NotEmptyLimitedString.validated(request::description.name, request.description),
        ) { name, description ->
            name to description
        }
}

data class CreateTaskRequest(
    @field:Schema(requiredMode = Schema.RequiredMode.REQUIRED, description = "Team ID")
    val teamId: UUID,

    @field:Schema(requiredMode = Schema.RequiredMode.REQUIRED, description = "Name")
    val name: String,

    @field:Schema(requiredMode = Schema.RequiredMode.REQUIRED, description = "Description")
    val description: String,
)

data class CreateTaskResponse(
    @field:Schema(description = "Task ID") val taskId: UUID,
)

private fun TaskId.toResponse() = ok(CreateTaskResponse(taskId = this.value))
