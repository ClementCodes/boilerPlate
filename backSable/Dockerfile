# Étape 1: Construire l'application avec Maven
FROM maven:3.9.6-eclipse-temurin-21-jammy AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean install -DskipTests

# Étape 2: Créer l'image finale et légère
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app
COPY --from=build /app/target/sable-0.0.1-SNAPSHOT.jar app.jar
# EXPOSE 8080
# ENTRYPOINT ["java", "-jar", "app.jar"]
