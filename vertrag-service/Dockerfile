# Stage 1: mit JDK und Maven die JAR bauen
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Erst nur die pom.xml: Die Abhängigkeiten landen in einem eigenen Layer
# und werden nur neu geladen, wenn sich die pom.xml ändert.
COPY pom.xml .
RUN mvn -q -B dependency:go-offline

COPY src ./src
RUN mvn -q -B package -DskipTests

# Stage 2: nur JRE und JAR, ohne Quellcode und Build-Tools
FROM eclipse-temurin:21-jre
WORKDIR /app
RUN useradd --system --uid 1001 spring
COPY --from=build /app/target/*.jar app.jar
USER spring
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]