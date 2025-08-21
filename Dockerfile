# Stage 1: Build the Spring Boot application
FROM maven:3-openjdk-17 AS build

# Set the working directory inside the container
WORKDIR /app

# Copy the pom.xml and download dependencies to leverage Docker cache
# This step is a great optimization for faster builds
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy the source code
COPY src ./src

# Build the JAR file, skipping tests for speed
# You can remove -DskipTests if you want to run tests during the build
RUN mvn clean install -DskipTests

# Stage 2: Create the final runtime image
# Use a lightweight JRE (Java Runtime Environment) for a smaller image size
FROM eclipse-temurin:17-jre-focal

# Set the working directory
WORKDIR /app

# Copy the built JAR from the build stage to the final image
# The name of the JAR file might vary, so using a wildcard is a good practice
COPY --from=build /app/target/*.jar app.jar

# Expose the port your Spring Boot application runs on
EXPOSE 8080

# Command to run the application when the container starts
ENTRYPOINT ["java", "-jar", "app.jar"]