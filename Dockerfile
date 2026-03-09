FROM maven:3.8.6-openjdk-8-slim as build
ARG NEXUS_USERNAME
ARG NEXUS_PWD
ARG VERSION

WORKDIR /build
COPY pom.xml .
COPY ./src ./src
COPY mvn-setting.xml mvn-setting.xml
RUN --mount=type=cache,target=/root/.m2/ mvn clean package -DskipTests -U -s mvn-setting.xml -Dserver.user=$NEXUS_USERNAME -Dserver.pwd=$NEXUS_PWD


FROM openjdk:8-jdk-alpine
ARG SERVICE_NAME
ENV SERVICE_NAME=$SERVICE_NAME
WORKDIR /app
RUN mkdir /app/config
COPY --from=build /build/target/*.jar /app/${SERVICE_NAME}.jar
EXPOSE 8080
ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS -jar /app/$SERVICE_NAME.jar"]

