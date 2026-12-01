# Task Management API

Task Management API is a RESTful Spring Boot backend for creating, retrieving, updating, and deleting task records. It uses DTOs at the API boundary, Spring Data JPA with Hibernate for MySQL persistence, bean validation for request data, Swagger/OpenAPI for interactive documentation, and database-backed audit logging for annotated service methods.

The repository is organized with separate controller, service, mapper, repository, entity, DTO, exception, filter, interceptor, aspect, and configuration packages.

## Project Overview

The application exposes task-management operations over HTTP and stores tasks and execution audit records in MySQL. Incoming requests pass through registered servlet filters and Spring MVC interceptors before reaching controller methods. The controller delegates business operations to the service layer, while the mapper converts request and response objects to and from JPA entities.

Major responsibilities include:

- Exposing REST endpoints for task CRUD operations
- Validating task request payloads
- Persisting tasks and audit records through Spring Data JPA
- Mapping entities and DTOs manually
- Handling web request logging and controller execution timing
- Recording the execution result and duration of annotated service methods
- Providing generated Swagger/OpenAPI documentation

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Application runtime and language |
| Spring Boot 4.2.0 | Application framework |
| Spring Web MVC | REST controllers and HTTP handling |
| Spring Data JPA | Repository and persistence abstraction |
| Hibernate | JPA implementation |
| MySQL 8.4 | Docker database and persistent application data |
| MySQL Connector/J | Runtime JDBC driver |
| Bean Validation | Request validation |
| Spring AOP / AspectJ | Annotation-based audit interception |
| springdoc OpenAPI 3.0.2 | Swagger UI and OpenAPI JSON |
| Maven | Dependency management and build |
| Docker | Multi-stage application image |
| Docker Compose | Application and MySQL container orchestration |

## Features

- Create, retrieve, list, update, and delete tasks
- DTO-based request and response handling
- Manual mapping between `Task` entities and task DTOs
- Validation for task title and required priority/status fields
- Global exception advice with support for a custom not-found exception
- Request logging through a servlet filter
- Request controller execution timing through a Spring MVC interceptor
- Custom `@TrackExecution` annotation and AOP audit aspect
- Audit records persisted in the `audit_logs` table
- Swagger/OpenAPI metadata and interactive API documentation
- Hibernate schema update mode
- Dockerized Spring Boot application and MySQL database

## Project Architecture

| Package | Responsibility |
|---|---|
| `entity` | JPA entities (`Task`, `AuditLogs`) and task status/priority enums |
| `dtos` | API request and response objects |
| `mapper` | Manual conversion between task entities and DTOs |
| `respository` | Spring Data JPA repositories; the package name is intentionally spelled `respository` in the source |
| `service` | Task business operations and audit-log persistence |
| `controller` | REST endpoints and HTTP response mapping |
| `filter` | Servlet filters for request logging and API-key validation implementation |
| `interceptor` | Spring MVC request timing interceptor |
| `appConfig` | Web MVC configuration that registers interceptors |
| `Aop` | Aspect that processes methods annotated with `@TrackExecution` |
| `annotation` | Runtime annotation declaration for tracked method execution |
| `exception` | Custom exception and global exception advice |

```mermaid
flowchart LR
    Client --> Filter["Servlet filter"]
    Filter --> Interceptor["RequestTrackingInterceptor"]
    Interceptor --> Controller["TaskController"]
    Controller --> Service["TaskService"]
    Service --> Mapper["TaskMapper"]
    Mapper --> Service
    Service --> Repository["TaskRepository"]
    Repository --> JPA["Spring Data JPA / Hibernate"]
    JPA --> MySQL[(MySQL)]

    Service -. "@TrackExecution(\"Create_Task\")" .-> Aspect["AuditAspect"]
    Aspect --> AuditService["AuditService"]
    AuditService --> AuditRepository["AuditLogRepository"]
    AuditRepository --> MySQL
```

The registered `RequestLoggingFilter` runs at the servlet level. The interceptor is registered with Spring MVC and records controller execution time in application logs. The audit aspect applies only to methods carrying `@TrackExecution`; in the current code, that is `TaskService.createTask`.

## Database Design

### Task Entity

Hibernate manages the `task` table using `spring.jpa.hibernate.ddl-auto=update`. The entity contains:

| Field | Java type | Database mapping | Description |
|---|---|---|---|
| `id` | `Long` | Primary key, identity generated | Unique task identifier |
| `title` | `String` | Column | Task title |
| `description` | `String` | Column | Optional task description in the DTO |
| `taskPriorityEnum` | `TaskPriorityEnum` | String enum | Task priority |
| `taskStatusEnum` | `TaskStatusEnum` | String enum | Task status |
| `localDateTime` | `LocalDateTime` | Column | Response/model timestamp field |

The `localDateTime` field is mapped to the entity and response DTO, but no code currently assigns a value when creating or updating a task. Consequently, it may be `null` in API responses.

There are no JPA relationships or foreign keys in the task model.

### TaskPriorityEnum

- `HIGH`
- `MEDIUM`
- `LOW`

### TaskStatusEnum

- `PENDING`
- `IN_PROGRESS`
- `COMPLETED`

Enums are stored in string form through `@Enumerated(EnumType.STRING)`.

### Audit Logs

The `AuditLogs` entity maps to the explicit `audit_logs` table:

| Field | Java type | Description |
|---|---|---|
| `id` | `Long` | Primary key, identity generated |
| `operation` | `String` | Name of the method signature observed by AOP |
| `executionTimeMs` | `Long` | Method execution duration in milliseconds |
| `status` | `String` | `SUCCESS` or `FAILED` |
| `timestamp` | `LocalDateTime` | Audit event creation time |
| `details` | `String` | Success text or exception message; persisted as a column up to 1000 characters |

## API Endpoints

Base URL: `http://localhost:8080`

All task endpoints share the base path `/api/task`.

| Method | URL | Purpose | Request body | Success response |
|---|---|---|---|---|
| `POST` | `/api/task` | Create a task | `TaskRequestDto` | `200 OK`, `TaskResponseDto` |
| `GET` | `/api/task/{id}` | Retrieve one task | None | `200 OK`, `TaskResponseDto` |
| `GET` | `/api/task` | Retrieve all tasks | None | `200 OK`, `TaskResponseDto[]` |
| `PUT` | `/api/task/{id}` | Replace mutable task fields | `TaskRequestDto` | `200 OK`, `TaskResponseDto` |
| `DELETE` | `/api/task/{id}` | Delete a task | None | `200 OK`, empty body |

### Create a Task

```http
POST /api/task
Content-Type: application/json
```

```json
{
  "title": "Complete Spring Boot Project",
  "description": "Implement CRUD operations using Spring Boot",
  "taskPriorityEnum": "HIGH",
  "taskStatusEnum": "PENDING"
}
```

Example response:

```json
{
  "id": 1,
  "title": "Complete Spring Boot Project",
  "description": "Implement CRUD operations using Spring Boot",
  "taskPriorityEnum": "HIGH",
  "taskStatusEnum": "PENDING",
  "localDateTime": null
}
```

### Retrieve a Task

```http
GET /api/task/1
```

The response uses the same `TaskResponseDto` structure shown above.

### Retrieve All Tasks

```http
GET /api/task
```

Example response:

```json
[
  {
    "id": 1,
    "title": "Complete Spring Boot Project",
    "description": "Implement CRUD operations using Spring Boot",
    "taskPriorityEnum": "HIGH",
    "taskStatusEnum": "PENDING",
    "localDateTime": null
  }
]
```

### Update a Task

```http
PUT /api/task/1
Content-Type: application/json
```

```json
{
  "title": "Complete and review Spring Boot project",
  "description": "Finish CRUD implementation and verify API behavior",
  "taskPriorityEnum": "MEDIUM",
  "taskStatusEnum": "IN_PROGRESS"
}
```

The update operation changes the title, description, priority, and status of an existing task.

### Delete a Task

```http
DELETE /api/task/1
```

A successful deletion returns `200 OK` with an empty response body because the controller method is declared as `void`.

### Status Codes

| Code | Usage |
|---|---|
| `200 OK` | Controller operation completed successfully |
| `400 Bad Request` | Bean validation or request deserialization failed |
| `404 Not Found` | Declared in controller Swagger metadata for missing resources |
| `500 Internal Server Error` | Current missing-task paths throw `RuntimeException`, not `TaskNotFoundException`, so Spring's default handling may apply |
| `401 Unauthorized` | Returned by the API-key filter implementation, but it is not currently registered as a filter |

## Validation and Exception Handling

`TaskRequestDto` uses Jakarta Bean Validation:

| Field | Validation |
|---|---|
| `title` | `@NotBlank`; length must be from 3 to 100 characters with `@Size` |
| `description` | No validation constraints |
| `taskPriorityEnum` | `@NotNull` |
| `taskStatusEnum` | `@NotNull` |

Spring rejects invalid create and update request bodies before the service method is called because both controller methods use `@Valid`.

`TaskNotFoundException` is a custom `RuntimeException`, and `GlobalExceptionHandler` contains a `@ExceptionHandler` that returns its message with HTTP `404`. However, the current `TaskService` methods throw plain `RuntimeException` instances for missing tasks rather than `TaskNotFoundException`. The custom exception handler is therefore not reached for the existing missing-task paths.

The global handler does not currently define handlers for `MethodArgumentNotValidException` or other deserialization and validation exception types. Spring's standard validation error handling remains in effect for those cases.

## Filters, Interceptors and AOP

### Request Logging Filter

`RequestLoggingFilter` implements `jakarta.servlet.Filter` and is annotated with `@Component`, so Spring registers it automatically. It logs the following values before forwarding the request:

- Request URI
- HTTP method
- Local server name

### API-Key Validation Filter

`ApiKeyValidationFilter` implements `jakarta.servlet.Filter` and expects an `X-API-KEY` header whose value equals the class constant implementation value. A matching key proceeds through the filter chain; a missing or incorrect key sets HTTP `401`.

This filter class is not annotated with `@Component` and is not registered through a `FilterRegistrationBean` or other configuration. It is therefore not active in the current application and should not be documented as a working authentication mechanism.

### Request Tracking Interceptor

`RequestTrackingInterceptor` is registered in `WebConfig` through `WebMvcConfigurer.addInterceptors`.

- `preHandle` stores the start time on the request
- `postHandle` prints `Controller Exceuted`
- `afterCompletion` prints controller execution duration in milliseconds

The interceptor timing is printed to the application console; it is not persisted.

### Custom `@TrackExecution` AOP

`@TrackExecution` is a method-level, runtime-retained annotation.

`AuditAspect` uses an around advice on methods carrying `@TrackExecution`. It:

1. Starts a `System.currentTimeMillis()` timer
2. Executes the target method
3. Sets `SUCCESS` on normal completion
4. Sets `FAILED` and records the exception message when an exception is thrown
5. Stores operation name, duration, status, timestamp, and details through `AuditService`

Only `TaskService.createTask` is currently annotated. `AuditAspect` obtains the operation name from the joined method signature, rather than from the annotation's `value`.

## Swagger Documentation

Swagger/OpenAPI metadata is provided through `springdoc-openapi-starter-webmvc-ui`.

When the application is running:

- Swagger UI: [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)
- OpenAPI JSON: [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)

Open Swagger UI, expand the `Task Management` tag, select an endpoint, choose **Try it out**, enter the request values, and execute it.

The API does not use Spring Security or require a Swagger authorization value. The inactive API-key filter class must not be assumed to protect Swagger or task endpoints.

## Running Locally

### Prerequisites

- Java 21
- Maven, or use the included Maven Wrapper
- A running MySQL instance
- The `task_management` database created, or permission to let Hibernate use an existing database

No separate MySQL port or application port is configured in `application.properties`; the application uses port `8080` by default.

### Configure MySQL

Create or select a database, then supply the JDBC URL and credentials through environment variables:

```text
DB_URL=jdbc:mysql://localhost:3306/task_management
DB_USERNAME=<mysql-user>
DB_PASSWORD=<mysql-password>
```

If `DB_URL` and `DB_USERNAME` are omitted, `application.properties` defaults the URL to `jdbc:mysql://localhost:3306/task_management` and the username to `root`. `DB_PASSWORD` has no application-properties default and must be supplied.

PowerShell examples:

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/task_management"
$env:DB_USERNAME = "<mysql-user>"
$env:DB_PASSWORD = "<mysql-password>"
```

### Build and Run with Maven Wrapper

Windows:

```powershell
.\mvnw.cmd clean package
.\mvnw.cmd spring-boot:run
```

Linux or macOS:

```bash
./mvnw clean package
./mvnw spring-boot:run
```

The application is available at `http://localhost:8080`.

## Running with Docker

The Docker build is a two-stage Maven build:

1. The build stage uses `maven:3.9.9-eclipse-temurin-21`, copies the source and POM, and creates the executable JAR with tests skipped.
2. The runtime stage uses `eclipse-temurin:21-jre`, copies the JAR as `app.jar`, exposes port `8080`, and starts it with `java -jar app.jar`.

### Docker Compose Services

| Service | Image/build | Host port | Purpose |
|---|---|---|---|
| `mysql` | `mysql:8.4` | `3307` -> `3306` | MySQL database |
| `app` | Build from repository `Dockerfile` | `8080` -> `8080` | Spring Boot API |

Compose creates the `task_management` database. The application connects to MySQL with the service name `mysql` at `jdbc:mysql://mysql:3306/task_management`. The app starts only after MySQL passes its health check.

The `mysql_data` named volume persists MySQL data at `/var/lib/mysql`. Stopping containers does not remove this volume; `docker compose down` preserves it unless its separate removal option is used.

### `.env` Configuration

Docker Compose uses `MYSQL_ROOT_PASSWORD` for both the MySQL root password and the application's `DB_PASSWORD`. Store the real value only in the local `.env` file or the deployment secret system. Do not commit credentials.

Example `.env` shape:

```dotenv
MYSQL_ROOT_PASSWORD=<choose-a-local-password>
```

The repository `.gitignore` excludes `.env`. Never place a real credential in README examples or source code.

### Docker Commands

Run from the directory containing `docker-compose.yml`:

```bash
docker compose up --build -d
docker compose ps
docker compose logs app
docker compose down
```

After the containers are healthy and the application has started:

- API: [http://localhost:8080](http://localhost:8080)
- Swagger UI: [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)
- OpenAPI JSON: [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)

## Environment Variables

| Variable | Used by | Example | Purpose |
|---|---|---|---|
| `DB_URL` | Spring application | `jdbc:mysql://localhost:3306/task_management` | JDBC connection URL |
| `DB_USERNAME` | Spring application | `<mysql-user>` | Database username |
| `DB_PASSWORD` | Spring application | `<mysql-password>` | Database password |
| `MYSQL_ROOT_PASSWORD` | Docker Compose MySQL and app | `<local-root-password>` | Sets MySQL root password and supplies the app password |

No real credentials are included in this document.

## Future Improvements

Based on gaps visible in the current implementation, suitable improvements are:

- Replace plain `RuntimeException` throws with `TaskNotFoundException` and verify consistent `404` responses
- Add validation and deserialization handlers to `GlobalExceptionHandler`
- Automatically initialize `Task.localDateTime` at creation
- Register and configure the API-key filter only if API-key authentication is intended
- Add focused unit and integration tests for CRUD, validation, missing records, and audit logging
- Add pagination and sorting to the list endpoint if the task set grows
- Return explicit success response types for delete operations instead of relying on an empty `void` response

## Author

- GitHub: [https://github.com/sachin-120](https://github.com/sachin-120)
- LinkedIn: [https://www.linkedin.com/in/sachin-santosh-sharma-b93345404/](https://www.linkedin.com/in/sachin-santosh-sharma-b93345404/)
