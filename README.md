# UC10 – Labels & Validation

> Feature branch: `feature/UC10-LabelUpdateAndValidation`

## About

Adds user-owned labels and many-to-many note labelling, including duplicate-name validation and label/note ownership checks.

## What it does

- Creates, renames, lists, and deletes labels.
- Enforces case-insensitive label uniqueness per user.
- Attaches and detaches labels to/from notes.
- Validates ownership of both the label and the note.
- Removes the label from all notes before deleting it.
- Includes labels in `NoteResponseDto`.
- Adds CORS support for the React frontend at `http://localhost:5173`.
- Adds label API, service, and unit tests.

## What's included

- `entity/Label.java`, updated `entity/Note.java`
- `repository/LabelRepository.java`, updated `NoteRepository.java`
- `controller/LabelController.java`
- `service/LabelService.java`, `service/impl/LabelServiceImpl.java`
- `LabelRequestDto`, `LabelResponseDto`
- `DuplicateLabelException`, `LabelNotFoundException`
- `config/CorsConfig.java`
- `LabelApiEndToEndTest`, `LabelControllerTest`, `LabelServiceImplTest`

## API

| Method | Path | Purpose |
| --- | --- | --- |
| POST | `/api/labels` | Create a label |
| PUT | `/api/labels/{labelId}` | Rename a label |
| GET | `/api/labels` | List labels |
| DELETE | `/api/labels/{labelId}` | Delete a label |
| POST | `/api/labels/{labelId}/notes/{noteId}` | Assign label to note |
| DELETE | `/api/labels/{labelId}/notes/{noteId}` | Remove label from note |

**Author:** Dheeraj Buchha
