FROM openjdk:17
LABEL maintainer="com.fullstack"
ADD target/dockerhrmapp-0.0.1-SNAPSHOT.jar dockerhrmapp.jar
ENTRYPOINT ["java", "-jar", "dockerhrmapp.jar"]