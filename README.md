# UC7 – Note Creation & Retrieval

> Feature branch: `feature/UC7-Note`

## About

Exposes the first note APIs, allowing an authenticated user to create a note and list their own notes.

## What it does

- Exposes `POST /api/notes` and `GET /api/notes`.
- Reads the `Authorization` header, validates the JWT, and resolves the owner.
- Persists new notes against the authenticated user.
- Returns only the current user's notes, mapped to `NoteResponseDto`.
- Validates that a note title is present.

## What's included

- `controller/NoteController.java`
- `dto/request/NoteRequestDto.java`
- `dto/response/NoteResponseDto.java`
- `service/NoteService.java`
- `service/impl/NoteServiceImpl.java`
- `NoteControllerTest.java`, `NoteServiceImplTest.java`

## API

| Method | Path | Purpose |
| --- | --- | --- |
| POST | `/api/notes` | Create a note for the authenticated user |
| GET | `/api/notes` | List the authenticated user's notes |

## Notes

- Ownership is derived from the JWT subject, not from a client-supplied user ID.

**Author:** Dheeraj Buchha
