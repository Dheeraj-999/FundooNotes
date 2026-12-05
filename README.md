# UC11 – Reminder Management

> Feature branch: `feature/UC11-Reminders`

## About

Adds persistent, user-owned reminders attached to notes, with CRUD APIs and ownership validation.

## What it does

- Creates a reminder for a note at a future time.
- Lists a user's reminders in chronological order.
- Updates a reminder time and resets its notification state.
- Deletes or cancels a reminder.
- Prevents duplicate reminders for the same note and user.
- Validates note ownership and reminder ownership.
- Publishes a reminder event through the event-publisher abstraction.
- Adds exception mappings and end-to-end/unit tests.

## What's included

- `entity/Reminder.java`
- `repository/ReminderRepository.java`
- `controller/ReminderController.java`
- `service/ReminderService.java`, `service/impl/ReminderServiceImpl.java`
- `ReminderRequestDto`, `ReminderUpdateRequestDto`, `ReminderResponseDto`
- `DuplicateReminderException`, `ReminderNotFoundException`
- `ReminderApiEndToEndTest`, `ReminderControllerTest`, `ReminderServiceImplTest`

## API

| Method | Path | Purpose |
| --- | --- | --- |
| POST | `/api/reminders` | Schedule a reminder |
| GET | `/api/reminders` | List reminders |
| PUT | `/api/reminders/{reminderId}` | Change reminder time |
| DELETE | `/api/reminders/{reminderId}` | Cancel a reminder |

**Author:** Dheeraj Buchha
