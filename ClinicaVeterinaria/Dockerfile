# Etapa 1: build del jar
FROM maven:3.9.6-eclipse-temurin-21 AS build

WORKDIR /app
COPY pom.xml .
COPY src ./src

RUN mvn -q -e -DskipTests package

# Etapa 2: imagen final
FROM eclipse-temurin:21-jdk

WORKDIR /app
COPY --from=build /app/target/*SNAPSHOT.jar app_veterinaria.jar

EXPOSE 8080
ENTRYPOINT ["java","-jar","app_veterinaria.jar"]
