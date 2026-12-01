FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /workspace
COPY pom.xml .
COPY config-server/pom.xml config-server/pom.xml
COPY ticket-service/pom.xml ticket-service/pom.xml
COPY technical-service/pom.xml technical-service/pom.xml
COPY financial-service/pom.xml financial-service/pom.xml
COPY financial-service/src financial-service/src
RUN mvn -q -pl financial-service -am -DskipTests package

FROM maven:3.9.9-eclipse-temurin-17
WORKDIR /app
COPY --from=build /workspace/financial-service/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
