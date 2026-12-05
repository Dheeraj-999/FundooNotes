# UC1 – User Entity & Repository

> Feature branch: `feature/UC1-UserEntityRepository`

## About

Establishes the account persistence layer for Fundoo Notes. This branch introduces the first JPA entity and the Spring Data repository that later registration, login, and note-ownership flows depend on.

## What it does

- Maps a user account to the `users` table.
- Stores first name, a unique email address, and a password value.
- Generates the primary key with the database identity strategy.
- Looks users up by email through `UserRepository.findByEmail(...)`.
- Verifies the mapping and repository behaviour with dedicated tests.

## What's included

| Area | Files |
| --- | --- |
| Entity | `src/main/java/com/fundoo/notes/entity/User.java` |
| Repository | `src/main/java/com/fundoo/notes/repository/UserRepository.java` |
| Unit tests | `src/test/java/com/fundoo/notes/entity/UserTest.java` |
| Integration tests | `src/test/java/com/fundoo/notes/repository/UserRepositoryTest.java` |

## Notes

- The email column is unique, so duplicate accounts are rejected at the database level too.
- Password encoding is handled by the later security/token feature; this branch only provides the storage field.

**Author:** Dheeraj Buchha
