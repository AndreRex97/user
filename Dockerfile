# Use OpenJDK as base image
FROM openjdk:21-jdk

# Set app directory
WORKDIR /app

# Copy and build the JAR
COPY target/axs-ready-cash-user-1.0.0.jar app.jar

# Expose port
EXPOSE 8080

# Run the JAR
ENTRYPOINT ["java", "-jar", "app.jar"]
