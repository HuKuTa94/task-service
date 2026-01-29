package github.com.hukuta94.tasks.api.http.task

import github.com.hukuta94.tasks.api.http.API_V1_PUT_TASKS_UPDATE_NAME_DESCRIPTION
import github.com.hukuta94.tasks.api.http.API_V1_TASKS
import github.com.hukuta94.tasks.api.http.TASKS
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import jdk.jfr.Description
import org.springframework.http.MediaType
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
class UpdateTaskEndpointV1() {

    @Operation(
        summary = "Update the task",
        tags = [TASKS],
        operationId = "updateTask"
    )
    @ApiResponses(
        value = [
            ApiResponse(
                responseCode = "201",
                description = "Task was updated successfully",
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
                        schema = Schema(implementation = UpdateTaskErrorResponse::class)
                    ),
                ],
            ),
        ]
    )
    @PutMapping(API_V1_PUT_TASKS_UPDATE_NAME_DESCRIPTION)
    fun invoke(
        @PathVariable taskId: UUID,
        @PathVariable name: String?,
        @PathVariable description: String?,
    ) = UpdateTaskResponse(taskId = UUID.randomUUID())
}

data class UpdateTaskResponse(
    @Schema(description = "Task id") val taskId: UUID
)

data class UpdateTaskErrorResponse(val error: UpdateTaskRestError)

//private fun CreateTaskUseCaseError.toRestError() = when (this) {
//    CreateTaskUseCaseError.AlreadyExist ->
//        restBusinessError(UpdateTaskErrorResponse(UpdateTaskRestError.ALREADY_EXISTS))
//}
//
//private fun TaskId.toResponse() =
//    ok(UpdateTaskResponse(this.value.javaUUID))

enum class UpdateTaskRestError {
    ALREADY_EXISTS
}
