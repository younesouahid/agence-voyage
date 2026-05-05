# Agence Voyage

Java web application for managing travel agency workflows (circuits, flights, hotels, reservations, users).

## Project Structure

- src/main/java: Java source code (controllers, services, DAO, models, filters).
- src/main/resources: Hibernate and persistence configuration.
- src/main/webapp: JSPs, static assets, scripts, and web configuration.
- test: Test sources.

## Prerequisites

- Java (JDK 8+)
- Maven
- Application server (e.g., Tomcat)

## Build

```bash
mvn clean package
```

## Run

Deploy the generated WAR to your application server (Tomcat/Jetty) and open the app in a browser.
