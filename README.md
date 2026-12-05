# UC6 – Note Entity & Repository

> Feature branch: `feature/UC6-NoteEntityAndRepository`

## About

Adds the persistence model for notes, the core domain object of Fundoo Notes.

## What it does

- Maps notes to the `notes` table with an identity primary key.
- Stores title, description, pinned, archived, and trashed state.
- Links every note to its owning user (`@ManyToOne`, non-null `user_id`).
- Provides repository queries for all of a user's notes, active notes, and case-insensitive title search.
- Adds entity and repository tests.

## What's included

- `entity/Note.java`
- `repository/NoteRepository.java`
- `entity/NoteTest.java`
- `repository/NoteRepositoryTest.java`

## Notes

- Labels are attached to notes in UC10; this branch establishes the note model and ownership relationship.

**Author:** Dheeraj Buchha
