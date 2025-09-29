# Utiliser l'image de base OpenJDK
FROM openjdk:25-ea-24-slim-bullseye

# Définir le répertoire de travail
WORKDIR /app

# Copier le jar construit dans l'image
ARG JAR_FILE=target/*.jar

COPY ${JAR_FILE} /app/greeting.jar


# Exposer le port de l'application
EXPOSE 8080

# Commande pour exécuter l'application
ENTRYPOINT ["java", "-jar", "/app/greeting.jar"]