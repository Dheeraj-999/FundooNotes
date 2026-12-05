# UC12 – RabbitMQ Reminder Events

> Feature branch: `feature/UC12-RabbitMQ`

## About

Introduces RabbitMQ as the messaging layer for reminder events, replacing the simple in-process reminder flow with a durable queue and consumer.

## What it does

- Declares a durable reminder queue, direct exchange, and routing key.
- Configures JSON message conversion and Rabbit listener/template factories.
- Publishes `ReminderEvent` messages to RabbitMQ.
- Consumes reminder events with `@RabbitListener` and logs them.
- Adds a reminder creation endpoint that validates the JWT and note ownership before publishing.
- Adds RabbitMQ connection and queue properties.

## What's included

- `config/RabbitMQConfig.java`
- `event/ReminderEvent.java`
- `service/ReminderEventPublisher.java`
- `service/impl/RabbitMQReminderProducer.java`
- `service/impl/RabbitMQReminderConsumer.java`
- Updated `ReminderController.java` and `ReminderRequestDto.java`
- RabbitMQ settings in `application.properties`

## Notes

- The producer and consumer share `fundoo.reminder.exchange`, `fundoo.reminder.queue`, and the `reminder.created` routing key.
- This branch uses the broker path; UC11 introduced the persisted reminder CRUD model.

**Author:** Dheeraj Buchha
