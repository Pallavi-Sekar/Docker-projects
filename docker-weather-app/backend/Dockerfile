FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

COPY WeatherServer.java .

RUN javac WeatherServer.java

EXPOSE 3000

CMD ["java", "WeatherServer"]
