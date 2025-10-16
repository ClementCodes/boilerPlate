# ======================================================================
# ÉTAPE 1: BUILD - Utilise une image Maven pour construire l'artefact
# ======================================================================
# On nomme cette étape "build" pour pouvoir s'y référer plus tard
FROM maven:3.9.6-eclipse-temurin-17-jammy AS build

# Répertoire de travail dans le conteneur
WORKDIR /app

# 1. Copier uniquement le pom.xml pour télécharger les dépendances
#    Docker mettra cette couche en cache. Si le pom.xml ne change pas,
#    les dépendances ne seront pas re-téléchargées à chaque build.
COPY pom.xml .
RUN mvn dependency:go-offline

# 2. Copier le reste du code source
COPY src ./src

# 3. Lancer le build pour créer le package .jar
#    On saute les tests car ils devraient être exécutés dans une étape CI dédiée
RUN mvn clean package -DskipTests

# ======================================================================
# ÉTAPE 2: RUN - Utilise une image légère avec seulement l'environnement Java
# ======================================================================
FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

# Copier UNIQUEMENT le .jar final depuis l'étape "build"
# C'est la magie du multi-stage : on ne prend que ce qui est nécessaire.
COPY --from=build /app/target/*.jar app.jar

# Exposer le port sur lequel l'application s'exécutera DANS le conteneur
EXPOSE 8080

# Commande pour démarrer l'application
ENTRYPOINT ["java", "-jar", "app.jar"]