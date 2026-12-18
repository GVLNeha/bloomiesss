# ============================================================
#  Recipe for building and running the server (used by Render).
# ============================================================

# ---- Step 1: build the app with Maven and Java 17 ----
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

# Download the libraries first, so later builds are faster.
COPY pom.xml .
RUN mvn -B -q dependency:go-offline

# Copy the source code and build target/app.jar
COPY src ./src
RUN mvn -B -q package -DskipTests

# ---- Step 2: run the app with a small Java 17 image ----
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/app.jar app.jar

# Keep Java's memory use inside the small free server.
ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=75"

# Local default port. On Render the PORT variable is set for us.
EXPOSE 8080

CMD ["java", "-jar", "app.jar"]
