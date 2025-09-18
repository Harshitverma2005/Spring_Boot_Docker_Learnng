FROM openjdk:24-jdk-slim
COPY target/docker.jar docker.jar
# WORKDIR /app
CMD ["java", "-jar", "docker.jar"]