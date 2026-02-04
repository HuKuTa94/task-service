package github.com.hukuta94.tasks.api.http.task

import arrow.core.Either.Companion.zipOrAccumulate
import github.com.hukuta94.tasks.api.http.API_V1_TASK_BY_ID
import github.com.hukuta94.tasks.api.http.TASKS
import github.com.hukuta94.tasks.api.http.noContent
import github.com.hukuta94.tasks.api.http.notFound
import github.com.hukuta94.tasks.api.http.toDomainTaskId
import github.com.hukuta94.tasks.api.http.toInvalidParamsBadRequest
import github.com.hukuta94.tasks.api.http.validatedOptional
import github.com.hukuta94.tasks.core.application.usecase.team.UpdateTaskNameDescriptionUseCase
import github.com.hukuta94.tasks.core.application.usecase.team.UpdateTaskNameDescriptionUseCaseError
import github.com.hukuta94.tasks.core.domain.common.NotEmptyLimitedString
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
class UpdateTaskNameDescriptionEndpointV1(
    private val useCase: UpdateTaskNameDescriptionUseCase,
) {
    @Operation(
        summary = "Update the task name/description",
        tags = [TASKS],
        operationId = "updateTaskNameDescription"
    )
    @ApiResponses(
        value = [
            ApiResponse(
                responseCode = "200",
                description = "Task name/description were updated successfully",
                content = [
                    Content(
                        mediaType = MediaType.APPLICATION_JSON_VALUE,
                        schema = Schema(implementation = UpdateTaskNameDescriptionsRequest::class)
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
                        schema = Schema(implementation = UpdateTaskNameDescriptionsErrorResponse::class)
                    ),
                ],
            ),
        ]
    )
    @PatchMapping(API_V1_TASK_BY_ID)
    fun invoke(
        @PathVariable taskId: UUID,
        @RequestBody request: UpdateTaskNameDescriptionsRequest,
    ): ResponseEntity<*> = validateRequest(request).fold(
        ifLeft = { errors -> errors.toInvalidParamsBadRequest() },
        ifRight = { (name, description) ->
            useCase(
                taskId = taskId.toDomainTaskId(),
                name = name,
                description = description,
            ).fold(
                ifLeft = { useCaseError ->
                    when (useCaseError) {
                        UpdateTaskNameDescriptionUseCaseError.TaskNotFound -> notFound()
                    }
                },
                ifRight = {
                    noContent()
                }
            )
        },
    )

    private fun validateRequest(request: UpdateTaskNameDescriptionsRequest) =
        zipOrAccumulate(
            NotEmptyLimitedString.validatedOptional(request::name.name, request.name),
            NotEmptyLimitedString.validatedOptional(request::description.name, request.description),
        ) { name, description ->
            name to description
        }
}

data class UpdateTaskNameDescriptionsRequest(
    @field:Schema(
        nullable = true,
        description = "Name",
        requiredMode = Schema.RequiredMode.NOT_REQUIRED,
    )
    val name: String?,

    @field:Schema(
        nullable = true,
        description = "Description",
        requiredMode = Schema.RequiredMode.NOT_REQUIRED,
    )
    val description: String?,
)

data class UpdateTaskNameDescriptionsErrorResponse(val error: UpdateTaskNameDescriptionUseCaseError)
