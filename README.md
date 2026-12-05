# UC13 – Redis & OTP Storage

> Feature branch: `feature/UC13-RedisImplementation`

## About

Adds Redis-backed key-value storage and uses it for short-lived, single-use OTPs.

## What it does

- Configures a `RedisTemplate` with string keys and JSON values.
- Provides save, get, delete, exists, and expiry operations.
- Generates secure six-digit OTPs and stores them under `OTP:<email>`.
- Applies a configurable TTL (`app.redis.otp-expiration`, default 300 seconds).
- Verifies and deletes an OTP after a successful match.
- Exposes Redis utility endpoints for save, get, and delete.

## What's included

- `config/RedisConfig.java`
- `service/RedisService.java`, `service/impl/RedisServiceImpl.java`
- `service/OtpService.java`, `service/impl/OtpServiceImpl.java`
- `controller/RedisController.java`
- Redis properties in `application.properties`

## Notes

- OTPs are never stored in the relational database; Redis expires them automatically.
- The original OTP debug endpoints were removed in UC19 because they returned codes in HTTP responses.

**Author:** Dheeraj Buchha
