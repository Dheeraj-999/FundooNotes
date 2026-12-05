# UC14 – Note Caching

> Feature branch: `feature/UC14-Cache`

## About

Adds Spring Cache support to reduce repeated database reads when listing notes.

## What it does

- Enables caching with `@EnableCaching`.
- Caches `getAllNotes` results per user, keyed by the authenticated user's ID.
- Evicts the `notes` cache on create, update, pin, archive, trash, label assignment, and permanent deletion.
- Keeps cached data consistent with note and label mutations.
- Adds the cache dependency and configuration.

## What's included

- `config/CacheConfig.java`
- Updated `service/impl/NoteServiceImpl.java` with `@Cacheable` and `@CacheEvict`
- Cache settings in `pom.xml` and `application.properties`

## Notes

- The cache key is derived from the JWT, not from a client-provided user ID.
- Any write operation clears all note cache entries to avoid stale lists.

**Author:** Dheeraj Buchha
