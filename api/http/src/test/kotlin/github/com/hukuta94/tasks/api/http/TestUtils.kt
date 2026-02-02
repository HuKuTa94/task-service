package github.com.hukuta94.tasks.api.http

import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.module.kotlin.registerKotlinModule

val jsonMapper = ObjectMapper()
    .findAndRegisterModules()
    .registerKotlinModule()
