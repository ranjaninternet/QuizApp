# Quiz Project (Spring Boot)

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

created these entities:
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

Added DTOs for request and response handling, including:
- quiz create/update request
- quiz response and summary
- question and option request/response
- quiz submission and result response
- per-question feedback DTO

This helps avoid exposing entity objects directly in APIs.

### 3) Repository Layer

Added repository interfaces/classes for:
- `QuizRepository`
- `QuestionRepository`
- `OptionRepository`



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




