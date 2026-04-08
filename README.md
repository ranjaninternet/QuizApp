# Quiz Project (Spring Boot)

This is my Quiz backend project built with Spring Boot.  
The goal of this project is to create and manage quizzes with questions and options, and let users submit answers to get a result.

I built this project mainly to practice:
- REST API development
- Spring Data JPA relationships
- DTO-based request/response design
- Basic role-based endpoint protection idea

## Tech Stack

- Java 21
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- Spring Security (dependency added, role checks started)
- Lombok
- Maven

## What Is Implemented

### 1) Data Model (Entities)

I created these entities:
- `Quiz`
  - fields: `title`, `description`, `difficulty`
  - has many `Question`
- `Question`
  - fields: `text`, `points`
  - belongs to one `Quiz`
  - has many `Option`
- `Option`
  - fields: `text`, `isCorrect`
  - belongs to one `Question`
- `BaseEntity`
  - common fields: `id`, `createdAt`, `updatedAt`

### 2) DTO Layer

I added DTOs for request and response handling, including:
- quiz create/update request
- quiz response and summary
- question and option request/response
- quiz submission and result response
- per-question feedback DTO

This helps avoid exposing entity objects directly in APIs.

### 3) Repository Layer

I added repository interfaces/classes for:
- `QuizRepository`
- `QuestionRepository`
- `OptionRepository`

`QuizRepository` includes a custom query method to fetch quiz + questions + options together.

### 4) Service Layer

`QuizService` contains logic for:
- get all quizzes
- get quiz by id
- create quiz
- update quiz
- delete quiz
- calculate quiz result from submitted answers

### 5) Controller Layer

`QuizController` includes endpoints for:
- get all quizzes
- get quiz by id
- create quiz (admin)
- update quiz (admin)
- delete quiz (admin)
- submit quiz answers

Role checks using `@PreAuthorize` and authority checks are started in controller methods.

## Current API Endpoints (Planned/Implemented in Controller)

- `GET /quizzes`
- `GET /quizzes/{id}`
- `POST /quizzes`
- `PUT /quizzes/{id}`
- `DELETE /quizzes/{id}`
- `POST /quizzes/{id}/submit`

## Project Structure

```text
src/main/java/com/example/QuizApp/
  controller/
  service/
  Repository/
  entity/
  DTO/
src/main/resources/
  application.properties
pom.xml
```

## How to Run

1. Clone the project
2. Make sure Java 21 is installed
3. Run with Maven wrapper:

```bash
./mvnw spring-boot:run
```

Or build first:

```bash
./mvnw clean install
```

## Important Note (Current Status)

This project is currently in development and still needs cleanup/fixes before it can run successfully end-to-end.

Examples of pending work:
- missing or incorrect imports in multiple files
- some class/interface declarations need correction
- naming/typo issues in a few DTO files
- missing Spring Boot application starter class
- security configuration is not fully set up yet

So this README explains what has been developed in code design and structure, while final stabilization is still in progress.

## Next Improvements

- fix compilation issues and imports
- add main application class and run configuration
- complete validation annotations and DTO consistency
- finalize Spring Security config for roles
- add global exception handling
- add unit/integration tests
- add API documentation (Swagger/OpenAPI)

