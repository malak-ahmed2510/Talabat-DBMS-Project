# Flyway migrations

Place versioned SQL files in this directory.

Naming format:
```
V1__description.sql
V2__description.sql
V3__description.sql
```

Do not add executable migrations until the team has approved the baseline strategy and tested against a fresh disposable database. The current Hibernate configuration uses `hibernate.hbm2ddl.auto=update`; coordinate before using Flyway against a database Hibernate has already created.
