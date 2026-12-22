# the base image
FROM eclipse-temurin:17
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar
COPY datasets/ ./datasets
ENTRYPOINT ["java","-jar","/app.jar"]