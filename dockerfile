FROM openjdk:17-jdk-alpine
WORKDIR /app

# Instalar bash
RUN apk add --no-cache bash

COPY target/jrojas-0.0.1-SNAPSHOT.jar /app/jrojas-0.0.1-SNAPSHOT.jar
COPY wait-for-it.sh /app/wait-for-it.sh
RUN chmod +x /app/wait-for-it.sh
EXPOSE 8080
#CMD ["java", "-jar", "/app/jrojas-0.0.1-SNAPSHOT.jar"]
CMD ["/app/wait-for-it.sh", "mysql:3306", "--timeout=30", "--strict", "--", "java", "-jar", "/app/jrojas-0.0.1-SNAPSHOT.jar"]