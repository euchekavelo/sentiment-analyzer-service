# -------- STAGE 1: Сборка --------
FROM gradle:8.10-jdk17-alpine as builder
WORKDIR /build
COPY . .
RUN chmod +x ./gradlew
RUN ./gradlew clean bootJar -x test --no-daemon

# -------- STAGE 2: Подготовка JRE --------
FROM eclipse-temurin:17-alpine as jre-builder
WORKDIR /jre-build
COPY --from=builder /build/build/libs/*.jar sentiment-analyzer-service.jar
RUN jlink \
    --add-modules java.base,java.logging,java.net.http,java.sql,java.xml,java.management,java.desktop,java.naming,java.compiler,java.security.jgss,java.instrument,jdk.unsupported \
    --strip-debug \
    --strip-java-debug-attributes \
    --no-man-pages \
    --no-header-files \
    --compress=2 \
    --output /opt/jre

# -------- STAGE 3: Подготовка Runtime образа --------
FROM alpine:3.20
COPY --from=jre-builder /opt/jre /opt/jre
COPY --from=builder /build/build/libs/*.jar /app/sentiment-analyzer-service.jar
ENV PATH="/opt/jre/bin:$PATH"
ENV JAVA_HOME="/opt/jre"
EXPOSE 8080
WORKDIR /app
ENTRYPOINT ["sh", "-c", "java -jar sentiment-analyzer-service.jar"]
