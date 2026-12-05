# UC17 – Aspect-Oriented Logging & Profiling

> Feature branch: `feature/UC17-AOP`

## About

Uses Spring AOP to add cross-cutting logging and performance measurement to the service layer without changing business code.

## What it does

- Intercepts every `com.fundoo.notes.service..*` method.
- Logs method entry and completion with a short signature.
- Measures execution time in milliseconds with an `@Around` advice.
- Keeps controllers and services free of repetitive instrumentation.
- Writes profiling output through SLF4J.

## What's included

- `aspect/LoggingAspect.java` – before/after service logging.
- `aspect/PerformanceAspect.java` – around advice for timing.
- AspectJ dependencies in `pom.xml`.

## Notes

- The pointcut covers the service package only, so controller and repository calls are not instrumented.
- Profiling output is written at INFO level.

**Author:** Dheeraj Buchha
