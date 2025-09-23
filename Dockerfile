# ---------- stage 1: build ----------
FROM eclipse-temurin:17-jdk-alpine AS build
WORKDIR /src
COPY pom.xml ./
COPY .mvn/ .mvn/
COPY mvnw .
RUN chmod +x mvnw || true
RUN ./mvnw -q -DskipTests dependency:go-offline
COPY src ./src
RUN ./mvnw -q -DskipTests clean package

# ---------- stage 2: run ----------
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
EXPOSE 8080
COPY --from=build /src/target/*.jar app.jar
ENTRYPOINT ["sh","-c","java $JAVA_OPTS -jar app.jar"]