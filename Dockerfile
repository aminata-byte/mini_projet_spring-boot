# Étape 1 : compilation
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -q dependency:go-offline
COPY src ./src
RUN mvn -q -DskipTests package

# Étape 2 : exécution
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
# Console H2 désactivée en ligne (sécurité)
ENV H2_CONSOLE_ENABLED=false
EXPOSE 8082
ENTRYPOINT ["java", "-Xmx384m", "-jar", "app.jar"]
