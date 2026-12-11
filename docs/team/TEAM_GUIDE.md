# Team 139 — Talabat DBMS Project Guide

## Purpose
This guide explains the repository layout, local setup, collaboration rules, and the Phase 2 work split. Existing entity and application code is intentionally preserved.

## Current stack
- Java / Maven
- Hibernate ORM + Jakarta Persistence
- PostgreSQL
- Flyway (dependencies added; migration execution must be coordinated with the existing Hibernate schema setup)

## Before coding
1. Install JDK 25, Apache NetBeans, Maven, PostgreSQL, and pgAdmin.
2. Clone the repository and open it as an existing Maven project.
3. Create a local PostgreSQL database named `talabat`.
4. Configure the local database password in `src/main/resources/META-INF/persistence.xml`. Never commit personal credentials.
5. Pull the latest `main` and create a personal feature branch.
6. Run the existing application only against a disposable/local development database until schema and seed-data behavior have been verified.

## Repository map
- `src/main/java/com/talabat/entity/`: Existing JPA entities and composite-ID classes. Do not rename classes or change mappings without coordinating with the team.
- `src/main/java/com/talabat/main/Talabat.java`: Existing application entry point and seed data.
- `src/main/java/com/talabat/service/EntityOperations.java`: Starter location for the update/delete bonus methods.
- `src/main/resources/META-INF/persistence.xml`: Persistence-unit and local connection configuration.
- `src/main/resources/db/migration/`: Flyway versioned SQL migrations.
- `database/functions/`, `procedures/`, `views/`, `materialized_views/`, `indexes/`: SQL deliverables by type.
- `docs/`: ERD, screenshots, and team documentation.

## Git collaboration rules
1. Never work directly on `main`.
2. Create a branch per task, e.g. `feature/flyway-migrations`, `feature/entity-update-delete`, or `docs/team-guide`.
3. Keep commits focused and use clear messages.
4. Push the branch and open a Pull Request into `main`.
5. The PR must describe changed files, testing performed, and any schema impact.
6. Do not merge until the leader/reviewer checks the diff and the project still builds.
7. Pull the latest `main` before starting a new task.

## Important database safety note
The current `persistence.xml` uses `hibernate.hbm2ddl.auto=update`. Flyway is now available as a dependency, but the team must agree on one schema-management workflow before applying migrations to a database already created by Hibernate. Do not create a baseline migration that blindly recreates existing tables, and do not run destructive DDL on a database containing needed data.

## Phase 2 bonus
- **Migrations:** prepare at least two correctly ordered Flyway versioned SQL scripts based on the approved project schema. Coordinate the baseline strategy before execution.
- **Update/Delete:** implement reusable Java methods in `EntityOperations` using `EntityManager`, transactions, null checks, rollback handling, and safe handling of foreign-key relationships.

## Definition of done
- Maven project opens and dependencies resolve.
- Existing entities and seed code remain intact.
- Migration scripts are reviewed and tested on a fresh disposable database.
- Update and delete methods are tested against records in a local test database.
- Evidence screenshots and a short explanation are added under `docs/screenshots/`.
