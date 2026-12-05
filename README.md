# UC8 – Note State Management & Logging

> Feature branch: `feature/UC8-LoggingStatement`

## About

Completes the note lifecycle with pin, archive, and trash toggles, and adds structured logging across the note and user services.

## What it does

- Adds `PATCH /api/notes/{noteId}/pin`, `/archive`, and `/trash`.
- Validates note ownership before every state change.
- Automatically unpins a note when it is archived or trashed.
- Adds a `NoteNotFoundException` and maps it through the global handler.
- Adds INFO/WARN/DEBUG logging around note and user operations, including rejected and missing-token paths.
- Adds a password-hash generator test utility and expands note tests.

## What's included

- Updated `controller/NoteController.java` and `service/impl/NoteServiceImpl.java`.
- Updated `service/impl/UserServiceImpl.java` with logging.
- `exception/NoteNotFoundException.java` and handler mapping.
- `NoteControllerTest.java`, `NoteServiceImplTest.java`, `PasswordHashGeneratorTest.java`.

## API additions

| Method | Path | Purpose |
| --- | --- | --- |
| PATCH | `/api/notes/{noteId}/pin` | Toggle pinned state |
| PATCH | `/api/notes/{noteId}/archive` | Toggle archived state |
| PATCH | `/api/notes/{noteId}/trash` | Toggle trashed state |

**Author:** Dheeraj Buchha
