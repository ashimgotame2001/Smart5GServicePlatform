# API Gateway has no shared-module dependency
FROM gradle:8.14-jdk21-alpine AS builder
WORKDIR /build
COPY apiGateway /build/apiGateway
WORKDIR /build/apiGateway
RUN gradle bootJar --no-daemon -x test

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN adduser -D -s /bin/sh appuser && chown -R appuser /app
USER appuser
COPY --from=builder /build/apiGateway/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
