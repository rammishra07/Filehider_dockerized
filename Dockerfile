FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY target/FileHider-1.0-SNAPSHOT-jar-with-dependencies.jar app.jar

CMD ["java", "-jar", "app.jar"]
