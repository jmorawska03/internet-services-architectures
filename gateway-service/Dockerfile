FROM eclipse-temurin:21-jdk-alpine
ARG JAR_FILE=target/*.jar
# Kopiujemy do pliku app.jar
COPY ${JAR_FILE} app.jar
EXPOSE 8080
# Co zrobić przy starcie kontenera
ENTRYPOINT [ "java", "-jar", "/app.jar" ]