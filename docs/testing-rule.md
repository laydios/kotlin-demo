# Testing Rules

## Build and Development Commands
- **Build**: `./gradlew build`
- **Run Application**: `./gradlew bootRun`
- **Run All Tests**: `./gradlew test`
- **Run Single Test**: `./gradlew test --tests "com.iron.kotlin.demo.DemoApplicationTests"`
- **Docker Build**: `docker build -t demo/kotlin-demo:0.0.1 .`
- **Docker Compose**: `TAG=0.0.1 JAR_NAME=kotlin-demo JAR_VERSION=0.0.1-SNAPSHOT docker-compose up -d`
