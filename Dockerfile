FROM maven:latest
WORKDIR /app
COPY pom.xml .
COPY /src/main/java/Server ./src/main/java/Server
COPY /src/main/java/Main/Subscriber ./src/main/java/Main/Subscriber
COPY /src/main/java/Main/Models ./src/main/java/Main/Models
RUN mvn clean install
EXPOSE 8080
CMD mvn spring-boot:run