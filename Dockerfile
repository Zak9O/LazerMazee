FROM maven:latest
WORKDIR /app
COPY pom.xml .
COPY /src/main/java/Server ./src/main/java/Server
COPY /src/main/java/Model/Subscriber ./src/main/java/Model/Subscriber
COPY /src/main/java/Model/Models ./src/main/java/Model/Models
RUN mvn clean install
EXPOSE 8080
CMD mvn spring-boot:run