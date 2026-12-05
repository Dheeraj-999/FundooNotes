# UC5 – Exception Handling

> Feature branch: `feature/UC5-ExceptionHandling`

## About

Introduces consistent, client-friendly error responses across the API instead of leaking stack traces or returning generic failures.

## What it does

- Adds domain exceptions for duplicate emails and invalid credentials.
- Centralises exception-to-HTTP mapping in a `@RestControllerAdvice`.
- Returns a standard `ApiErrorResponseDto` with timestamp, status, error, message, path, and optional field errors.
- Maps validation failures to HTTP 400 with field-level messages.
- Keeps unexpected exceptions at HTTP 500 without exposing internals.
- Tests the handler behaviour.

## What's included

- `dto/response/ApiErrorResponseDto.java`
- `exception/DuplicateEmailException.java`
- `exception/InvalidCredentialsException.java`
- `exception/GlobalExceptionHandler.java`
- `GlobalExceptionHandlerTest.java` plus updated user-service tests.

## Error mapping

| Exception | Status |
| --- | --- |
| Duplicate email | 409 Conflict |
| Invalid credentials | 401 Unauthorized |
| Bean validation | 400 Bad Request |
| Unexpected exception | 500 Internal Server Error |

**Author:** Dheeraj Buchha
