# UC19 – Password Reset with Email OTP

> Feature branch: `feature/UC19-password-reset`

## About

Adds a complete, secure forgot-password flow using a six-digit OTP delivered by email and stored temporarily in Redis.

## What it does

- Exposes `POST /api/users/forgot-password` and `POST /api/users/reset-password`.
- Generates a secure OTP and emails it to registered users.
- Stores the OTP in Redis with a TTL and makes it single-use.
- Validates the OTP before updating the password.
- Hashes the new password with BCrypt.
- Returns the same generic message for known and unknown emails to prevent account enumeration.
- Maps invalid or expired OTPs to HTTP 400 and email-delivery failures to HTTP 503.
- Removes the old debug OTP HTTP endpoints that exposed codes in responses.
- Documents SMTP configuration in `MAIL_SETUP.md`.

## What's included

- `controller/PasswordResetController.java`
- `service/PasswordResetService.java`, `service/impl/PasswordResetServiceImpl.java`
- `service/MailService.java`, `service/impl/SmtpMailService.java`
- `config/MailConfig.java`
- `ForgotPasswordRequestDto`, `ResetPasswordRequestDto`
- `InvalidOtpException`, `EmailDeliveryException`
- `PasswordResetControllerTest`, `PasswordResetServiceImplTest`, `SmtpMailServiceTest`
- `MAIL_SETUP.md` and updated `RedisController.java`

## API

| Method | Path | Purpose |
| --- | --- | --- |
| POST | `/api/users/forgot-password` | Request an OTP by email |
| POST | `/api/users/reset-password` | Verify OTP and set a new password |

## Notes

- Requires Redis and valid SMTP credentials; see `MAIL_SETUP.md`.

**Author:** Dheeraj Buchha
