package github.com.hukuta94.tasks.api.http.task

import github.com.hukuta94.tasks.api.http.API_V1_TASKS
import github.com.hukuta94.tasks.api.http.TASKS
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import org.springframework.http.MediaType
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
class ChangeTaskPriorityEndpointV1() {

    @Operation(
        summary = "Change the task priority",
        tags = [TASKS],
        operationId = "changeTaskPriority"
    )
    @ApiResponses(
        value = [
            ApiResponse(
                responseCode = "201",
                description = "Task priority was updated successfully",
                content = [
                    Content(
                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                        schema = Schema(implementation = ChangeTaskPriorityRequest::class)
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
                        schema = Schema(implementation = ChangeTaskPriorityErrorResponse::class)
                    ),
                ],
            ),
        ]
    )
    @PutMapping(API_V1_TASKS)
    fun invoke(@RequestBody request: ChangeTaskPriorityRequest) = ChangeTaskPriorityResponse(
        taskId = UUID.randomUUID(),
        priority = 1,
    )
}

data class ChangeTaskPriorityRequest(
    @Schema(
        requiredMode = Schema.RequiredMode.REQUIRED,
        description = "External id of the task"
    ) val externalId: String,
    @Schema(requiredMode = Schema.RequiredMode.REQUIRED, description = "Priority") val priority: Int,
)

data class ChangeTaskPriorityResponse(
    @Schema(description = "Task id") val taskId: UUID,
    @Schema(requiredMode = Schema.RequiredMode.REQUIRED, description = "Priority") val priority: Int,
)

data class ChangeTaskPriorityErrorResponse(val error: ChangeTaskPriorityRestError)

//private fun CreateTaskUseCaseError.toRestError() = when (this) {
//    CreateTaskUseCaseError.AlreadyExist ->
//        restBusinessError(ChangeTaskPriorityErrorResponse(ChangeTaskPriorityRestError.ALREADY_EXISTS))
//}
//
//private fun TaskId.toResponse() =
//    ok(ChangeTaskPriorityResponse(this.value.javaUUID))

enum class ChangeTaskPriorityRestError {
    ALREADY_EXISTS
}
