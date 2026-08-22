FROM eclipse-temurin:17-jdk-alpine AS build
WORKDIR /app
COPY siwes-project-main/.mvn .mvn
COPY siwes-project-main/mvnw siwes-project-main/pom.xml ./
RUN chmod +x mvnw && ./mvnw dependency:go-offline -DskipTests
COPY siwes-project-main/src src
RUN ./mvnw package -DskipTests

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/target/ticketing-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-XX:MaxRAMPercentage=75.0","-jar","app.jar"]
