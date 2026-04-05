FROM gradle:8.14-jdk21 AS build

WORKDIR /app

COPY gradle gradle/
COPY settings.gradle.kts .
COPY app/build.gradle.kts .
COPY app app/
COPY data data/
COPY db db/
COPY domain domain/

RUN gradle :app:bootJar --no-daemon -x :db:generateJooq

FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

COPY --from=build /app/app/build/libs/*.jar app.jar

RUN apk add --no-cache tini

EXPOSE 8080

ENTRYPOINT ["/sbin/tini", "--", "java", "-jar", "app.jar"]
