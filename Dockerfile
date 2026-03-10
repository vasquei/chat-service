# =========================
# Build stage
# =========================
FROM container-registry.oracle.com/graalvm/jdk:25 AS build

WORKDIR /app

# Install Maven inside build image
RUN microdnf install -y maven && microdnf clean all

# Copy project files
COPY pom.xml .
COPY src src

# Build Spring Boot JAR
RUN mvn clean package -DskipTests

# =========================
# Runtime stage
# =========================
FROM container-registry.oracle.com/graalvm/jdk:25

WORKDIR /app

# Copy built JAR
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8081

ENTRYPOINT ["java", "-XX:+UseContainerSupport", "-jar", "app.jar"]
