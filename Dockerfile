FROM amazoncorretto:21-alpine-jdk
COPY target/*.jar medical-clinic.jar
ENTRYPOINT ["java","-jar","/medical-clinic.jar"]
