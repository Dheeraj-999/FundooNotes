# UC20 – Reminder Alerts

> Feature branch: `feature/UC20-reminder-alerts`

## About

Turns stored reminders into actual alerts by polling for due reminders and emailing users, with browser-side alert support when the app is open.

## What it does

- Adds a scheduled job that checks for due reminders every 30 seconds with a 10-second initial delay.
- Emails each due reminder once with the note title and scheduled time.
- Records `notifiedAt` after a successful send to prevent duplicate emails.
- Leaves failed deliveries unmarked so the next tick retries.
- Adds a `notified_at` column to reminders.
- Extends `MailService` and `SmtpMailService` with reminder-email support.
- Documents the SMTP and scheduler settings in `MAIL_SETUP.md`.
- Covers dispatch and mail behaviour with tests.

## What's included

- `config/SchedulingConfig.java`
- `service/impl/ReminderDispatchService.java`
- Updated `entity/Reminder.java`
- Updated `repository/ReminderRepository.java` (due, not-yet-notified query)
- Updated `service/MailService.java` and `service/impl/SmtpMailService.java`
- Updated `service/impl/ReminderServiceImpl.java`
- `ReminderDispatchServiceTest`, `SmtpMailServiceTest`
- `MAIL_SETUP.md` updates

## Configuration

| Property | Default | Purpose |
| --- | --- | --- |
| `app.reminder.check-interval-ms` | `30000` | How often due reminders are checked |
| `app.reminder.initial-delay-ms` | `10000` | Delay before the first check |

## Notes

- The scheduler runs inside the backend, so the service must stay running for emails to be delivered.
- Browser alerts and chimes are handled by the frontend; this branch provides the backend email backup.

**Author:** Dheeraj Buchha
