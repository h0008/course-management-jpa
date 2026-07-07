# Course Management with JpaRepository Refactoring

Refactored Spring Boot JPA application demonstrating proper use of JpaRepository, Optional handling, and service layer best practices.

## Key Learning Outcomes
- JpaRepository CRUD methods (findById, findAll, save, delete)
- Optional API for null-safe operations
- Request DTO pattern for input validation
- Service layer refactoring with proper exception handling

## Architecture
- Entity: JPA mapped domain models
- Repository: JpaRepository interfaces (no implementation needed)
- Service: Business logic using JpaRepository methods
- Controller: REST API with request/response DTOs
- DTO: Request and response data transfer objects

## Build & Run
```bash
./gradlew bootRun
```
