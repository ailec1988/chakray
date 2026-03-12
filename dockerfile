# ===== Stage 1: Build =====
FROM maven:3.9.9-eclipse-temurin-21 AS build

WORKDIR /app

# Copiar proyecto
COPY . .

# Build del proyecto
RUN mvn clean package -DskipTests

# ===== Stage 2: Runtime =====
FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

# Copiar jar generado
COPY --from=build /app/target/*.jar app.jar

# Puerto de Spring Boot
EXPOSE 8080

# Ejecutar aplicacion
ENTRYPOINT ["java","-jar","app.jar"]
