# ===========================
# Stage 1: Build
# ===========================
FROM maven:3.9.11-eclipse-temurin-21-alpine AS build

WORKDIR /app

# Copy pom.xml first (for dependency caching)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy project source
COPY src ./src

# Build jar file without running tests
RUN mvn clean package -DskipTests

# ===========================
# Stage 2: Run
# ===========================
FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

ENV SERVER_PORT=8083 \
    DB_HOST=swiftcart-user-auth-db \
    DB_PORT=5432 \
    DB_NAME=swiftcart_user_auth_db \
    DB_USER=postgres \
    DB_PASSWORD=postgres \
    JWT_SECRET=mySecretKey1234567890

EXPOSE 8083

ENTRYPOINT ["java","-jar","app.jar"]
