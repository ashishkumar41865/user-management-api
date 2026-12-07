# Module 05: Java Web & REST API Development

Spring Boot REST API for user management (CRUD) with MVC layering, JPA/Hibernate,
bean validation and centralised error handling. Tested with JUnit/MockMvc and Postman.

## Stack
Java 17, Spring Boot 3.3.5, Spring Web, Spring Data JPA (Hibernate), Bean Validation, H2 (default) or MySQL, Maven.

## Run
    mvn spring-boot:run
API: http://localhost:8080/api/users    H2 console: http://localhost:8080/h2-console
(JDBC URL: jdbc:h2:mem:userdb, user: sa, empty password)

## Test
    mvn test

## Endpoints
| Method | Path | Description | Success |
|--------|------|-------------|---------|
| POST | /api/users | Create user | 201 + Location |
| GET | /api/users | List users | 200 |
| GET | /api/users/{id} | Get one user | 200 |
| PUT | /api/users/{id} | Update user | 200 |
| DELETE | /api/users/{id} | Delete user | 204 |

Errors: 400 validation or malformed JSON, 404 user not found, 409 duplicate email, 500 unexpected.

## Sample request
    POST /api/users
    {"name": "Asha Rao", "email": "asha@example.com", "age": 25}

## Sample error (400)
    {"timestamp": "...", "status": 400, "error": "Bad Request", "message": "Validation failed",
     "path": "/api/users", "fieldErrors": {"name": "name must be 2 to 100 characters"}}

## Structure
    controller/  HTTP layer (routes, status codes)
    service/     business rules, transactions
    repository/  Spring Data JPA interfaces
    model/       JPA entity
    dto/         request/response records (API contract)
    exception/   custom exceptions + @RestControllerAdvice

## Postman
Import postman/User-API.postman_collection.json. Variable baseUrl defaults to http://localhost:8080.

## Using MySQL
See the commented lines in src/main/resources/application.properties.
