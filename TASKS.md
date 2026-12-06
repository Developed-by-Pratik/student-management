# Student Management Practice Tasks

The application is an intentionally incomplete REST API. It starts, validates incoming request bodies, and formats the exceptions already handled by `GlobalExceptionHandler`. Student CRUD calls return `501 Not Implemented` until you complete the service tasks.

Work through these tasks in order; run the app and exercise each endpoint as you go.

## 1. Complete student creation

- [ ] Inject `StudentRepository` into `StudentServiceImpl`.
- [ ] Map `StudentRequest` to `Student`, persist it, and map the saved entity to `StudentResponse`.
- [ ] Reject an email already in use with a domain-specific exception.
- [ ] Add a matching `409 Conflict` response to `GlobalExceptionHandler`.
- [ ] Verify `POST /api/v1/students` returns `201 Created` and a `Location` header.

## 2. Add DTO mapping

- [ ] Create a small mapper (or private mapping methods) for request-to-entity and entity-to-response conversions.
- [ ] Keep entities out of controller responses.
- [ ] Add tests for mapping every student field, including the generated ID.

## 3. Implement read operations

- [ ] Implement `findAll` and `findById`.
- [ ] Throw `StudentNotFoundException` when an ID does not exist.
- [ ] Add a derived repository query for filtering by course or last name.
- [ ] Test empty results, matching results, and an unknown ID.

## 4. Implement update and delete

- [ ] Implement `update` without replacing the entity ID.
- [ ] Decide and implement how email changes interact with uniqueness checks.
- [ ] Implement `delete`, returning `404 Not Found` for an unknown ID.
- [ ] Verify update and delete HTTP status codes.

## 5. Practice validation

- [ ] Try invalid and boundary values for every constraint on `StudentRequest`.
- [ ] Add a cross-field or custom validation rule (for example, course-specific age requirements).
- [ ] Improve the validation response if multiple violations occur for the same field.
- [ ] Add controller tests asserting `400 Bad Request` and field-level error details.

## 6. Grow the API

- [ ] Add pagination and sorting to `GET /api/v1/students`.
- [ ] Add search/filter query parameters and use appropriate repository methods.
- [ ] Add an endpoint-specific DTO if partial updates are supported.
- [ ] Add integration tests for the complete CRUD flow using the H2 database.
- [ ] Review status codes, resource URLs, request/response shapes, and error consistency.
