FROM openjdk:21-jdk-slim
LABEL authors="aza"

WORKDIR /app

COPY target/WorkFlowHR-*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]