# UC16 – Excel Note Import

> Feature branch: `feature/UC16-ExcelIntegration`

## About

Adds secure bulk note import from `.xlsx` files using Apache POI and a dedicated Spring Batch job.

## What it does

- Accepts a multipart Excel upload at `POST /api/batch/import/notes`.
- Validates the Bearer JWT and resolves the authenticated user.
- Rejects empty uploads and non-`.xlsx` files.
- Reads the first sheet, skips the header, and ignores empty rows.
- Validates imported titles (required, maximum 255 characters).
- Writes notes in chunks of 20 for the authenticated user.
- Cleans up the temporary uploaded file after the job starts.
- Returns the execution ID and status.

## What's included

- `config/ExcelNoteImportConfig.java`
- `controller/ExcelImportController.java`
- `dto/request/NoteExcelRow.java`
- Apache POI and Spring Batch dependencies and properties

## API

| Method | Path | Purpose |
| --- | --- | --- |
| POST | `/api/batch/import/notes` | Import notes from an `.xlsx` file |

## Expected spreadsheet shape

| Column A | Column B |
| --- | --- |
| Title | Description |

**Author:** Dheeraj Buchha
