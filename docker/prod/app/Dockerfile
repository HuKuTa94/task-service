FROM amazoncorretto:21-alpine3.21-jdk

WORKDIR /app

COPY configuration/build/libs/tasks.jar tasks.jar

ENTRYPOINT ["java", "-jar", "tasks.jar"]