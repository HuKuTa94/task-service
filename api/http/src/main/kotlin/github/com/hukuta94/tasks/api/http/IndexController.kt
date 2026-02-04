package github.com.hukuta94.tasks.api.http

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/")
class IndexController {

    @GetMapping
    fun index() = HELLO

    companion object {
        private const val HELLO = "Hello World"
    }
}