# UC3 – User Service & Controller

> Feature branch: `feature/UC3-ServiceController`

## About

Adds the first end-to-end user registration flow: an HTTP endpoint, a service interface, and a service implementation backed by the user repository.

## What it does

- Exposes `POST /api/users/register`.
- Accepts and validates a `UserRegisterRequestDto`.
- Rejects an email that is already registered.
- Persists the new user and returns HTTP 201 with `UserResponseDto`.
- Keeps controller logic thin by delegating business rules to `UserService`.

## What's included

- `controller/UserController.java` – registration endpoint.
- `service/UserService.java` – user-service contract.
- `service/impl/UserServiceImpl.java` – duplicate-email check and persistence.
- `controller/UserControllerTest.java`, `service/impl/UserServiceImplTest.java` – endpoint and service tests.

## Notes

- Password hashing, login, and JWT generation are introduced in UC4; this branch is the registration milestone.

**Author:** Dheeraj Buchha
