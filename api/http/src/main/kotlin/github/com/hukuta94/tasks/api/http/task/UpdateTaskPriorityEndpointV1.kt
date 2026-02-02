package github.com.hukuta94.tasks.api.http.task

import github.com.hukuta94.tasks.api.http.API_V1_TASK_UPDATE_PRIORITY
import github.com.hukuta94.tasks.api.http.TASKS
import github.com.hukuta94.tasks.api.http.noContent
import github.com.hukuta94.tasks.api.http.notFound
import github.com.hukuta94.tasks.api.http.restBusinessError
import github.com.hukuta94.tasks.api.http.toDomainTaskId
import github.com.hukuta94.tasks.api.http.toInvalidParamsBadRequest
import github.com.hukuta94.tasks.api.http.validated
import github.com.hukuta94.tasks.core.application.usecase.team.UpdateTaskPriorityUseCase
import github.com.hukuta94.tasks.core.application.usecase.team.UpdateTaskPriorityUseCaseError
import github.com.hukuta94.tasks.core.domain.team.Priority
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
class UpdateTaskPriorityEndpointV1(
    private val useCase: UpdateTaskPriorityUseCase,
) {
    @Operation(
        summary = "Update the task priority",
        tags = [TASKS],
        operationId = "updateTaskPriority"
    )
    @ApiResponses(
        value = [
            ApiResponse(
                responseCode = "204",
                description = "Task priority was updated successfully",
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
                description = "Not found",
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
                        schema = Schema(implementation = UpdateTaskPriorityErrorResponse::class)
                    ),
                ],
            ),
        ]
    )
    @PatchMapping(API_V1_TASK_UPDATE_PRIORITY)
    fun invoke(
        @PathVariable taskId: UUID,
        @RequestBody request: UpdateTaskPriorityRequest,
    ): ResponseEntity<*> = validateRequest(request).fold(
        ifLeft = { errors -> errors.toInvalidParamsBadRequest() },
        ifRight = { priority ->
            useCase(
                taskId = taskId.toDomainTaskId(),
                priority = priority,
            ).fold(
                ifLeft = { useCaseError ->
                    when (useCaseError) {
                        UpdateTaskPriorityUseCaseError.TaskNotFound -> notFound()
                        UpdateTaskPriorityUseCaseError.PriorityIsOutOfBound -> restBusinessError(
                            UpdateTaskPriorityErrorResponse(
                                UpdateTaskPriorityRestError.PRIORITY_IS_OUT_OF_BOUNDS
                            )
                        )
                    }
                },
                ifRight = {
                    noContent()
                }
            )
        },
    )

    private fun validateRequest(request: UpdateTaskPriorityRequest) =
        Priority.validated(request::priority.name, request.priority)

}

data class UpdateTaskPriorityRequest(
    @field:Schema(requiredMode = Schema.RequiredMode.REQUIRED, description = "Priority")
    val priority: Int,
)

data class UpdateTaskPriorityErrorResponse(val error: UpdateTaskPriorityRestError)

enum class UpdateTaskPriorityRestError {
    PRIORITY_IS_OUT_OF_BOUNDS,
}
