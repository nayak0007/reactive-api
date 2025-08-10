FROM eclipse-temurin:17-jdk-alpine
VOLUME /tmp
RUN apk add --no-cache ca-certificates
COPY target/*.jar app.jar
ENTRYPOINT ["java", "-Djavax.net.debug=ssl", "-jar", "/app.jar"]