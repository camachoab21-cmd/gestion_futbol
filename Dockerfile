FROM eclipse-temurin:21-jdk
COPY target/gestion_futbol-1.jar app.jar
EXPOSE 8125
ENTRYPOINT ["java", "-jar", "app.jar"]