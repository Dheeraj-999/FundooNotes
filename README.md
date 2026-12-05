# UC2 – Request & Response DTOs

> Feature branch: `feature/UC2-DTO`

## About

Defines the API contract for user registration and login. The DTO layer keeps JPA entities out of HTTP responses and centralises Jakarta Bean Validation rules.

## What it does

- Validates incoming registration and login payloads.
- Requires a non-blank name/email/password and a well-formed email address.
- Returns safe user details (`id`, `firstName`, `email`) without exposing the password.
- Returns the JWT token and a status message after login.
- Adds unit tests for validation and response objects.

## What's included

- `dto/request/LoginRequestDto.java` – email/password login payload.
- `dto/request/UserRegisterRequestDto.java` – first name, email, password registration payload.
- `dto/response/LoginResponseDto.java` – token and message returned by login.
- `dto/response/UserResponseDto.java` – safe registered-user representation.
- `RequestDtoValidationTest.java`, `ResponseDtoTest.java` – DTO tests.

## Notes

- Validation messages are written for direct display to API clients.
- This branch introduces the contracts only; controllers and services are added in UC3.

**Author:** Dheeraj Buchha
