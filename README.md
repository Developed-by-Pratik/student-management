# Student Management API

A Spring Boot project for practicing request validation, REST API design, JPA, DTOs, entities, and global exception handling. The API is intentionally incomplete: CRUD service methods currently return `501 Not Implemented` until you complete their TODOs.

## Requirements

- Java 25
- Maven

## Run the application

```bash
mvn spring-boot:run
```

The API is available at `http://localhost:8080`. The project uses an in-memory H2 database, so its data is cleared when the application stops.

The H2 console is available at `http://localhost:8080/h2-console`:

- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `root`
- Password: `root`

## API routes

Base path: `/api/v1/students`

| Method | Path | Purpose |
| --- | --- | --- |
| `POST` | `/api/v1/students` | Create a student |
| `GET` | `/api/v1/students` | List students |
| `GET` | `/api/v1/students/{id}` | Get a student |
| `PUT` | `/api/v1/students/{id}` | Replace a student's details |
| `DELETE` | `/api/v1/students/{id}` | Delete a student |

Example request body:

```json
{
  "firstName": "Ada",
  "lastName": "Lovelace",
  "email": "ada@example.com",
  "age": 20,
  "course": "Computer Science"
}
```

`StudentRequest` has basic Jakarta Bean Validation constraints. Invalid request bodies return `400 Bad Request` with field-level details. Errors handled by `GlobalExceptionHandler` use a consistent response shape. The CRUD routes are wired, but service implementations in `StudentServiceImpl` are TODOs and return `501` until completed.

## Practice tasks

Follow the exercises in [TASKS.md](TASKS.md). They guide you through implementing persistence and DTO mapping, completing CRUD, handling duplicate emails, adding tests, and extending the API.

Run the test/build lifecycle with:

```bash
mvn test
```
