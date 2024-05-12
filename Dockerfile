FROM openjdk:17

COPY target/products-0.0.1-SNAPSHOT.jar app.jar

## java -jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]

## File -> Image -> Container