# Tiny Tasks Backend

This project is the backend service for the Tiny Tasks application. It provides a RESTful API for managing tasks.

## Description
The `tiny-tasks-service` is a Spring Boot application designed to handle task management operations. It includes functionalities for creating, reading, updating, and deleting tasks, along with robust error handling.

## Technologies Used
*   **Java**: Version 21
*   **Spring Boot**: 3.5.7
*   **Spring Data JPA**: For database interaction
*   **Spring Web**: For building RESTful APIs
*   **PostgreSQL**: Relational database
*   **Lombok**: To reduce boilerplate code
*   **Maven**: Build automation tool

## Getting Started

### Prerequisites
*   Java 21
*   Maven
*   A running PostgreSQL instance

### Building the project
To build the project, navigate to the root directory and run:
```bash
mvn clean install
```

### Running the application
You can run the application using the Spring Boot Maven plugin:
```bash
mvn spring-boot:run
```
Alternatively, you can build a JAR file and run it:
```bash
java -jar target/tiny-tasks-service-0.0.1-SNAPSHOT.jar
```

The application will start on port 8080 by default.

## API Endpoints

### Tasks
*   `GET /api/tasks`: Get all tasks
*   `GET /api/tasks/{id}`: Get a task by ID
*   `POST /api/tasks`: Create a new task
*   `PUT /api/tasks/{id}`: Update an existing task
*   `DELETE /api/tasks/{id}`: Delete a task by ID

## Configuration
Database connection settings and other application properties can be configured in `src/main/resources/application.properties`. A sample configuration is provided in `src/main/resources/application.properties.example`.
