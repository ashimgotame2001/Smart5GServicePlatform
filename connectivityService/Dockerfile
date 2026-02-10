FROM gradle:8.14-jdk21-alpine AS builder
WORKDIR /build
COPY connectivityService /build/connectivityService
COPY shared-module /build/shared-module
WORKDIR /build/connectivityService
RUN gradle bootJar --no-daemon -x test

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN adduser -D -s /bin/sh appuser && chown -R appuser /app
USER appuser
COPY --from=builder /build/connectivityService/build/libs/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
