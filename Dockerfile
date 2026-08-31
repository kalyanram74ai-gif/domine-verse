<<<<<<< HEAD
# Multi-stage build for DomainVerse
FROM maven:3.9-eclipse-temurin-17 AS backend-build
WORKDIR /app
COPY backend/pom.xml .
COPY backend/src ./src
RUN mvn -q -DskipTests package

FROM eclipse-temurin:17-jre-alpine AS backend
WORKDIR /app
COPY --from=backend-build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]

# Frontend build stage (optional standalone)
FROM node:20-alpine AS frontend-build
WORKDIR /app
COPY frontend/package.json frontend/package-lock.json* ./
RUN npm install --omit=dev || npm install
COPY frontend/ .
RUN npm run build

FROM nginx:alpine AS frontend
COPY --from=frontend-build /app/dist /usr/share/nginx/html
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]
=======
FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

COPY backend/pom.xml ./backend/pom.xml
COPY backend/src ./backend/src

RUN apt-get update && apt-get install -y curl && rm -rf /var/lib/apt/lists/*

RUN mvn -q -f /app/backend/pom.xml package -DskipTests

EXPOSE 8080

CMD ["sh", "-c", "java -jar /app/backend/target/enterprisepro-erp-1.0.0-SNAPSHOT.jar --spring.profiles.active=default"]
>>>>>>> 14080663157351ab005a04f65e97a7b6a262b4f6
