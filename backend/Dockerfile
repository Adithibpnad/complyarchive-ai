FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN ./mvnw -v >/dev/null 2>&1 || true
RUN apk add --no-cache maven && mvn clean package -DskipTests
EXPOSE 8080
CMD ["java", "-jar", "target/complyarchive-ai-1.0.0.jar"]
