from eclipse-temurin:17-jdk-alpine

WORKDIR /app
COPY target/*.jar app.jar

Expose 8080
ENTRYPOINT ["java","-jar","app.jar"]