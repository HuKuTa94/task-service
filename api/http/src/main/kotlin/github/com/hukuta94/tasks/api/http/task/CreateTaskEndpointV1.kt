package github.com.hukuta94.tasks.api.http.task

import github.com.hukuta94.tasks.api.http.API_V1_TASKS
import github.com.hukuta94.tasks.api.http.TASKS
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import org.springframework.http.MediaType
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
class CreateTaskEndpointV1() {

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
            ApiResponse(
                responseCode = "422",
                description = "Business error",
                content = [
                    Content(
                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                        schema = Schema(implementation = CreateTaskErrorResponse::class)
                    ),
                ],
            ),
        ]
    )
    @PostMapping(API_V1_TASKS)
    fun invoke(@RequestBody request: CreateTaskRequest) = CreateTaskResponse(taskId = UUID.randomUUID())
}

data class CreateTaskRequest(
    @Schema(
        requiredMode = Schema.RequiredMode.REQUIRED,
        description = "External id of the task"
    ) val externalId: String,
    @Schema(requiredMode = Schema.RequiredMode.REQUIRED, description = "Name") val name: String,
)

data class CreateTaskResponse(
    @Schema(description = "Task id") val taskId: UUID
)

data class CreateTaskErrorResponse(val error: CreateTaskRestError)

//private fun CreateTaskUseCaseError.toRestError() = when (this) {
//    CreateTaskUseCaseError.AlreadyExist ->
//        restBusinessError(CreateTaskErrorResponse(CreateTaskRestError.ALREADY_EXISTS))
//}
//
//private fun TaskId.toResponse() =
//    ok(CreateTaskResponse(this.value.javaUUID))

enum class CreateTaskRestError {
    ALREADY_EXISTS
}
