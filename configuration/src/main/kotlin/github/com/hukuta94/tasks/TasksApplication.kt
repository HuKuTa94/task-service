package github.com.hukuta94.tasks

import github.com.hukuta94.tasks.configuration.TasksApplicationConfiguration
import org.springframework.boot.runApplication

@Suppress(
    "SpreadOperator",
    "Reason: Spring requires spread operator to run application",
)
fun main(args: Array<String>) {
    runApplication<TasksApplicationConfiguration>(*args)
}
