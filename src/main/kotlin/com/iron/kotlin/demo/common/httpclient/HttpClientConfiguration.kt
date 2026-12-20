package com.iron.kotlin.demo.common.httpclient

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.reactive.function.client.WebClient

@Configuration(proxyBeanMethods = false)
class HttpClientConfiguration {

    @Bean
    fun httpClient(): WebClient = WebClient.builder().build()
}
