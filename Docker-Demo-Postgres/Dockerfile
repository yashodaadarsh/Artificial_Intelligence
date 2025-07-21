FROM openjdk:latest
ADD target/Docker-Postgres.jar docker-postgres.jar

ENTRYPOINT ["java" , "-jar" , "docker-postgres.jar"]