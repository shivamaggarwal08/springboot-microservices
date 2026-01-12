FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY user-service/pom.xml user-service/
COPY order-service/pom.xml order-service/
COPY product-service/pom.xml product-service/
COPY product-service/src product-service/src
RUN mvn clean package -DskipTests -pl product-service -am

FROM eclipse-temurin:17-jdk-jammy
WORKDIR /app
COPY --from=build /app/product-service/target/product-service-1.0.0-SNAPSHOT.jar app.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"]
