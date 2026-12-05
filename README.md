# UC18 – Note Edit & Permanent Delete

> Feature branch: `feature/UC18-note-edit-delete`

## About

Completes the note lifecycle by letting users edit a note's title and description and permanently remove notes that are already in the trash.

## What it does

- Adds `PUT /api/notes/{noteId}` to update title and description.
- Adds `DELETE /api/notes/{noteId}` for permanent deletion.
- Requires the note to be in the trash before permanent deletion.
- Returns `400 Bad Request` when a note is deleted without first being trashed.
- Removes dependent reminders and label links before deleting the note so foreign keys do not block it.
- Re-validates the JWT and note ownership for both operations.
- Evicts the notes cache after edits and deletes.

## What's included

- Updated `controller/NoteController.java`
- Updated `service/NoteService.java` and `service/impl/NoteServiceImpl.java`
- `exception/NoteNotInTrashException.java`
- Updated `exception/GlobalExceptionHandler.java`
- `repository/ReminderRepository.java` (delete by note ID)
- `NoteEditDeleteControllerTest.java`, `NoteEditDeleteServiceImplTest.java`

## API

| Method | Path | Purpose |
| --- | --- | --- |
| PUT | `/api/notes/{noteId}` | Edit title and description |
| DELETE | `/api/notes/{noteId}` | Permanently delete a trashed note |

## Notes

- The delete endpoint is intentionally strict: a note must first be moved to trash with `PATCH /api/notes/{noteId}/trash`.

**Author:** Dheeraj Buchha
