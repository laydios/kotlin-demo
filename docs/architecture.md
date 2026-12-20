# Architecture

The project is a Kotlin Spring Boot application (v2.5.5) using WebFlux for reactive programming.

## Project Structure
- `com.iron.kotlin.demo.controller`: REST controllers providing API endpoints (e.g., `/api/demo/info`).
- `com.iron.kotlin.demo.service`: Business logic layer.
- `com.iron.kotlin.demo.model`: Data models (e.g., `Person`).
- `com.iron.kotlin.demo.configs`: Configuration classes for Swagger and SQS.
- `com.iron.kotlin.demo.subscribe`: Components for handling SQS event subscriptions.

## Key Technical Stack
- **Language**: Kotlin 2.0.21
- **Framework**: Spring Boot 4.2.0 (WebFlux)
- **Documentation**: Swagger UI (`http://localhost:8080/swagger-ui/index.html`)
- **Logging**: Kotlin-logging (SLF4J wrapper)
- **AWS Integration**: AWS SDK for STS and SQS (via `SqsSubscriber` and `SqsEventSubscribeService`)
- **JDK**: Java 25

## Common Packages
- `com.iron.kotlin.demo.common`: Components and enums shared across multiple application areas.
- `com.iron.kotlin.demo.common.httpclient`: Shared configuration exposing a Spring-managed `WebClient` for outbound HTTP communication. Services own request construction and response/error handling.
