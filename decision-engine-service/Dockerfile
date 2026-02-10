FROM gradle:8.14-jdk21-alpine AS builder
WORKDIR /build
COPY decision-engine-service /build/decision-engine-service
COPY shared-module /build/shared-module
WORKDIR /build/decision-engine-service
RUN gradle bootJar --no-daemon -x test

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN adduser -D -s /bin/sh appuser && chown -R appuser /app
USER appuser
COPY --from=builder /build/decision-engine-service/build/libs/*.jar app.jar
EXPOSE 8086
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
