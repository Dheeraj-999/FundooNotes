# UC4 – Token Generation & Password Encoding

> Feature branch: `feature/UC4-TokenGenAndEncoding`

## About

Adds BCrypt password encoding and stateless JWT authentication to the user module.

## What it does

- Encodes passwords with Spring Security's BCrypt encoder before saving.
- Verifies submitted passwords against the stored hash.
- Generates signed HMAC-SHA256 JWTs with the user's email as the subject.
- Validates JWT signatures and expiry, and extracts the subject.
- Adds `POST /api/users/login`, returning a token and success message.
- Reads the signing secret and expiry from `app.jwt.*`.

## What's included

- `config/PasswordConfig.java` – BCrypt encoder bean.
- `service/PasswordService.java` + `impl/PasswordServiceImpl.java` – hashing and matching.
- `service/TokenService.java` + `impl/JwtTokenService.java` – JWT creation and validation.
- `controller/UserController.java` – login endpoint added.
- `service/impl/UserServiceImpl.java` – registration hashing and login flow.
- Tests for JWT, password, user service, and controller.
- JWT properties added to `application.properties`.

## API

| Method | Path | Purpose |
| --- | --- | --- |
| POST | `/api/users/login` | Authenticate and receive a JWT |

## Notes

- Tokens are stateless; later note APIs use the token subject to identify the owner.

**Author:** Dheeraj Buchha
