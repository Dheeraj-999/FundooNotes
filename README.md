# UC9 – JMS Integration

> Feature branch: `feature/UC9-JMSIntegration`

## About

Decouples post-registration work by publishing user-registration events to ActiveMQ instead of handling everything inside the registration request.

## What it does

- Enables JMS listeners with `@EnableJms`.
- Publishes a `UserRegistrationEvent` to `user.registration.queue` after a user is saved.
- Serialises events to JSON with a dedicated `ObjectMapper` configuration.
- Consumes the same queue with a `@JmsListener` and logs the event.
- Introduces a publisher abstraction so the transport can be swapped.
- Adds ActiveMQ configuration to `application.properties`.

## What's included

- `config/JmsConfig.java`, `config/ObjectMapperConfig.java`
- `event/UserRegistrationEvent.java`
- `service/UserRegistrationEventPublisher.java`
- `service/impl/JmsUserRegistrationEventPublisher.java`
- `service/impl/UserRegistrationEventConsumer.java`
- Updated `UserServiceImpl.java` to publish after registration.

## Notes

- Registration no longer performs notification work inline; it hands the event to the broker.

**Author:** Dheeraj Buchha
