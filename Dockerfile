FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY target/availability-service-0.0.1-SNAPSHOT.jar /app/availability-service.jar

EXPOSE 8082

ENTRYPOINT ["java", "-jar", "/app/availability-service.jar"]