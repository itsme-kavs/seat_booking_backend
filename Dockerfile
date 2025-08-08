FROM maven:3.9.6-eclipse-temurin-21 AS build
COPY . .
RUN mvn clean install
 
# Runtime stage
FROM eclipse-temurin:21-jdk
COPY --from=build /target/seatbooking-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]

