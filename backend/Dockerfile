FROM eclipse-temurin:17-jre

WORKDIR /app

COPY build/libs/studysiege-backend-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 9090

ENTRYPOINT ["java","-jar","app.jar"]