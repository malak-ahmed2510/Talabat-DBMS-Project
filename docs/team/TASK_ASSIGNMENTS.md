# Team 139 — Suggested Task Assignment

Assign people to the tasks in the team meeting. One person may own more than one small task, but every task must have one clearly named owner.

| Task | Scope | Expected deliverable |
|---|---|---|
| T1 — Project integration | Verify Maven/JDK/PostgreSQL setup and run the existing project locally | Setup notes and successful-run evidence |
| T2 — Flyway configuration | Review Flyway dependencies and decide the safe baseline strategy with the leader | Documented Flyway configuration and test plan |
| T3 — Migration scripts | Create at least two ordered versioned SQL migrations from the approved schema/change requirements | Versioned SQL files under `src/main/resources/db/migration/` |
| T4 — Update methods | Implement EntityManager update methods for selected existing entities | Methods in `EntityOperations.java` and test evidence |
| T5 — Delete methods | Implement EntityManager delete methods, respecting foreign keys and cascade rules | Methods in `EntityOperations.java` and test evidence |
| T6 — Review & documentation | Review PRs, test integration, capture screenshots, update docs | Approved PRs and evidence |

## Ownership rules
- T2 owns the Flyway strategy; T3 must not invent schema changes independently.
- T4 and T5 coordinate edits to `EntityOperations.java`. Prefer one shared branch or separate methods integrated by the owner to avoid merge conflicts.
- Any entity/schema mapping change requires review by the leader before implementation.
- Do not edit existing entity names or remove current seed data as part of scaffolding.
