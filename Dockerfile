FROM eclipse-temurin:17-jre
COPY target/rest-demo.jar app.jar
EXPOSE 9090
ENTRYPOINT ["java","-jar","/app.jar"]