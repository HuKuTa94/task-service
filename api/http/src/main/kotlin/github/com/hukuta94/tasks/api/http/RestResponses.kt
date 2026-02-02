package github.com.hukuta94.tasks.api.http

import arrow.core.Nel
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import io.swagger.v3.oas.annotations.media.Schema
import org.springframework.http.HttpStatus
import java.net.URI

typealias Message = String

data class ValidationError(val field: String, val message: Message)

fun restBusinessError(response: Any): ResponseEntity<Any> =
    ResponseEntity
        .unprocessableEntity()
        .contentType(MediaType.APPLICATION_JSON)
        .body(response)

fun Nel<ValidationError>.toInvalidParamsBadRequest(): ResponseEntity<*> =
    ResponseEntity
        .badRequest()
        .contentType(MediaType.APPLICATION_JSON)
        .body(InvalidParamsResponse(this.all))

fun ok(body: Any? = null) = ResponseEntity.ok(body)

fun created(location: URI) = ResponseEntity.created(location).build<Any>()

fun noContent() = ResponseEntity.noContent().build<Any>()

fun notFound() = ResponseEntity.notFound().build<Any>()

@Schema(name = "Bad request")
data class InvalidParamsResponse(
    @param:Schema val errors: List<ValidationError>,
) {
    @field:Schema(allowableValues = ["BAD_REQUEST"])
    val type: String = "BAD_REQUEST"
}
