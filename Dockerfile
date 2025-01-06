FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

# Copy the project, including Maven Wrapper files
COPY ./firstproject ./firstproject

# Install Maven
RUN apk update && \
    apk add --no-cache maven

RUN apk add --no-cache inotify-tools

# Ensure the Maven wrapper is executable
RUN chmod +x ./firstproject/mvnw

# Create a user and group with UID and GID 1000
RUN addgroup -g 1000 appgroup && \
    adduser -u 1000 -G appgroup -D appuser

# Change ownership of the working directory
RUN chown -R appuser:appgroup /app

USER appuser
# Change the working directory to the project directory
WORKDIR /app/firstproject

# # Run the full Maven build lifecycle, including 'package' and 'spring-boot:repackage'
# RUN ./mvnw clean package spring-boot:repackage -DskipTests

# # Now, the 'target' directory exists inside the Docker image, so we copy the JAR file from there.
# # Copy the JAR file from the container's target directory to the app directory in the image
# WORKDIR /app
# RUN cp ./firstproject/target/*.jar  ./app.jar

# Expose application port
EXPOSE 8080

# Enable devtools for real-time updates
# ENTRYPOINT ["java", "-Dspring.devtools.remote.secret=your_secret", "-Dspring.devtools.livereload.enabled=true", "-jar", "app.jar"]

ENTRYPOINT ["mvn", "clean", "spring-boot:run"]