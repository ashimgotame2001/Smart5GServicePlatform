FROM gradle:8.14-jdk21-alpine AS builder
WORKDIR /build
COPY locationService /build/locationService
COPY shared-module /build/shared-module
WORKDIR /build/locationService
RUN gradle bootJar --no-daemon -x test

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN adduser -D -s /bin/sh appuser && chown -R appuser /app
USER appuser
COPY --from=builder /build/locationService/build/libs/*.jar app.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
