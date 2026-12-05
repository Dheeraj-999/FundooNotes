# UC15 – Spring Batch Processing

> Feature branch: `feature/UC15-BatchProcessing`

## About

Adds a Spring Batch pipeline and a REST trigger for running chunk-oriented jobs.

## What it does

- Configures a chunk-oriented `noteProcessingJob` with reader, processor, and writer steps.
- Reads sample records, upper-cases them in the processor, and logs them in the writer.
- Commits in chunks of two records.
- Exposes `POST /api/batch/run` to launch the job with a unique `run.id`.
- Returns the job name, execution ID, and status.
- Adds Spring Batch configuration and disables automatic job execution at startup.

## What's included

- `config/BatchConfig.java`
- `controller/BatchJobController.java`
- Batch dependency and properties in `pom.xml` / `application.properties`

## API

| Method | Path | Purpose |
| --- | --- | --- |
| POST | `/api/batch/run` | Launch `noteProcessingJob` |

**Author:** Dheeraj Buchha
