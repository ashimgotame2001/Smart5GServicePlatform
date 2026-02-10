# Build stage: shared-module is built as dependency, then auth-service
FROM gradle:8.14-jdk21-alpine AS builder
WORKDIR /build
COPY auth-service /build/auth-service
COPY shared-module /build/shared-module
WORKDIR /build/auth-service
RUN gradle bootJar --no-daemon -x test

# Run stage
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN adduser -D -s /bin/sh appuser && chown -R appuser /app
USER appuser
COPY --from=builder /build/auth-service/build/libs/*.jar app.jar
EXPOSE 8085
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
