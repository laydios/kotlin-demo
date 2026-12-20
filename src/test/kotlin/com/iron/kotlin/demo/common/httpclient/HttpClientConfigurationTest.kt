package com.iron.kotlin.demo.common.httpclient

import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.web.reactive.function.client.WebClient

@SpringBootTest
class HttpClientConfigurationTest {

    @Autowired
    private lateinit var webClient: WebClient

    @Test
    fun `provides a shared WebClient bean`() {
        assertNotNull(webClient)
    }
}
