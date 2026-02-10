FROM gradle:8.14-jdk21-alpine AS builder
WORKDIR /build
COPY identification-service /build/identification-service
COPY shared-module /build/shared-module
WORKDIR /build/identification-service
RUN gradle bootJar --no-daemon -x test

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN adduser -D -s /bin/sh appuser && chown -R appuser /app
USER appuser
COPY --from=builder /build/identification-service/build/libs/*.jar app.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
