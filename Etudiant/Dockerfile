FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app

# Copier le pom et les sources
COPY pom.xml .
COPY src ./src

# Construire le jar (sans tests pour aller plus vite)
RUN mvn -q -DskipTests clean package

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Copier le jar généré depuis l'étape de build
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8083

ENTRYPOINT ["java","-jar","/app/app.jar"]


