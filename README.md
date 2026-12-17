# Talabat — DBMS Project (Team 139)

A complete **Database Management System** project modeling the **Talabat** food-delivery platform, built across **Phase 1** (ERD, Relational Schema, PostgreSQL DDL) and **Phase 2** (Code-First JPA/Hibernate Integration, Advanced PostgreSQL Objects, Flyway Migrations, and EntityManager CRUD Operations).

| Project Detail | Value |
|---|---|
| **Project Name** | Talabat |
| **Team ID** | 139 |
| **Assigned TA** | Nagwa Moustafa |
| **Academic Level** | Level 2 |
| **Department** | General (Mainstream) |
| **Faculty** | Faculty of Computers and Information Sciences — Ain Shams University |

---

## Team Members

| # | Name | Seat No. | Level | Department |
|---|---|---|---|---|
| 1 | ملك احمد صابر عباس | 20251700827 | 2 | General |
| 2 | ندي محمود عادل عبدالقادر مرسي ابوالنصر | 20251700896 | 2 | General |
| 3 | نيفين سامح شحاتة صيني | 20251700921 | 2 | General |
| 4 | منه الله شريف حلمي محمود محمد | 20251700844 | 2 | General |
| 5 | ملك شريف رمضان امام علي | 20251700830 | 2 | General |
| 6 | بسملة سامح مظهر محمد نجيب القاضي | 20251700152 | 2 | General |
| 7 | سما عمرو عبدالرحمن سعد السيد | 20251701172 | 2 | General |
| 8 | جني سامح عبدالعظيم محمد الدمرداش | 20251700185 | 2 | General |

---

## System Overview & Schema Design

The database models users and their addresses, stores and branches, items (`PreparedItem` and `Product`), branch-level product stock, store-level item pricing, orders with order items, and riders with their vehicles (`Bike` and `Motorcycle`):

- **15 Relational Tables**: `USERS`, `USER_ADDRESS`, `RIDERS`, `RIDER_ADDRESS`, `BIKE`, `MOTORCYCLE`, `STORE`, `BRANCH`, `ITEM`, `PreparedItem`, `Product`, `SELLS`, `STOCK`, `"ORDER"`, `CONTAINS`.
- **Specialization Mappings**:
  - `Vehicle` (`@MappedSuperclass` with shared `vehicle_seq`) $\rightarrow$ `BIKE` & `MOTORCYCLE` (Option 8B: subclass-only tables).
  - `Item` (`InheritanceType.JOINED`) $\rightarrow$ `PreparedItem` & `Product` (Option 8A: superclass + subclass tables).
- **Composite Primary Keys**: `@IdClass` (`UserAddressId`, `RiderAddressId`) and `@EmbeddedId` (`SellsId`, `StockId`, `ContainsId`).

---

## Technology Stack

- **Java**: JDK 25
- **ORM / Persistence**: Hibernate ORM `6.4.0.Final` & Jakarta Persistence API `3.1.0`
- **Database**: PostgreSQL (`42.6.0` JDBC Driver)
- **Migrations (Bonus 1)**: Flyway `10.20.1` (`flyway-core`, `flyway-database-postgresql`, `flyway-maven-plugin`)
- **Build & IDE**: Apache Maven & Apache NetBeans IDE

---

## Repository Structure

```text
Talabat-DBMS-Project/
├── pom.xml                                      # Maven dependencies & Flyway plugin config
├── README.md                                    # Project documentation
├── database/
│   ├── views/                                   # Views SQL & execution screenshots
│   │   ├── SQL/
│   │   │   ├── top_users_view.sql
│   │   │   └── most_ordered_store_branch_view.sql
│   │   └── Screenshots/
│   ├── materialized_views/                      # Materialized View SQL & screenshots
│   │   ├── SQL/
│   │   └── Screenshots/
│   ├── functions/                               # PL/pgSQL Functions & screenshots
│   │   ├── SQL/function.sql
│   │   └── Screenshots/
│   ├── procedures/                              # PL/pgSQL Stored Procedures & screenshots
│   │   ├── SQL/talabat_procedures.sql
│   │   └── Screenshots/
│   └── indexes/                                 # Indexes SQL & execution screenshots
│       ├── SQL/
│       └── Screenshots/
└── src/main/
    ├── java/com/talabat/
    │   ├── entity/                              # 15 JPA Entities + Vehicle + 5 Composite Key IDs
    │   ├── main/
    │   │   ├── Talabat.java                     # Hibernate schema creation & data seeding
    │   │   └── FlywayRunner.java                # Programmatic Flyway migration runner
    │   └── service/
    │       └── EntityOperations.java            # Bonus 2: EntityManager Update & Delete operations
    └── resources/
        ├── META-INF/persistence.xml             # JPA / Hibernate configuration (TalabatPU)
        └── db/migration/                        # Bonus 1: Flyway versioned migrations
            ├── V1__initial_schema.sql
            ├── V2__advanced_db_objects.sql
            └── V3__add_columns.sql
```

---

## Phase 2 Implemented Features

1. **Code-First Schema & Data Seeding**:
   - All 15 tables mapped using JPA/Hibernate annotations in `com.talabat.entity.*`.
   - [`Talabat.java`](src/main/java/com/talabat/main/Talabat.java) seeds at least 2 records into every table.
2. **Advanced Database Objects & Optimization**:
   - **Views**: `Top_Users`, `Most_ordered_store_branch` (multi-table join + CTEs).
   - **Materialized View**: `user_fav_store` (aggregates each user's favorite store and most ordered item).
   - **Functions**: `calculate_total_points(p_order_id)`, `calculate_time_order(p_order_id)`.
   - **Stored Procedures**: `place_order`, `assign_rider_and_dispatch`, `update_order_status`, `set_item_out_of_stock`.
   - **Indexes**: 6 B-tree indexes (`idx_branch_city`, `idx_branch_store_id`, `idx_order_rider_id`, `idx_order_total_amount`, `idx_orders_user_id`, `idx_users_city`).
3. **Bonus Task 1 — Flyway Migrations**:
   - `V1__initial_schema.sql`: Creates all 15 tables, sequences, primary keys, unique constraints, and foreign keys.
   - `V2__advanced_db_objects.sql`: Deploys all views, materialized view, functions, stored procedures, and indexes.
   - `V3__add_columns.sql`: Controlled schema evolution (`created_at` on `users`, `is_active` on `store`, `is_available` on `riders`) without data loss.
4. **Bonus Task 2 — Java Update & Delete Operations**:
   - [`EntityOperations.java`](src/main/java/com/talabat/service/EntityOperations.java) implements `updateUser` and `deleteUser` using `EntityManager` transactions.

---

## Local Setup & Running Instructions

> **Note:** Place the cloned repository in an **English-only path** (no Arabic folder names in the path) so NetBeans' `exec-maven-plugin` resolves the classpath properly.

1. **Create PostgreSQL Databases** in pgAdmin:
   ```sql
   CREATE DATABASE talabat;
   CREATE DATABASE talabat_flyway;
   ```
2. **Configure Your Local Password** (do not commit your personal password):
   - Update `YOUR_POSTGRES_PASSWORD` in `src/main/resources/META-INF/persistence.xml` (and in `FlywayRunner.java` / `pom.xml` if running Flyway).
3. **Run in NetBeans**:
   - **Code-First Schema & Seeding**: Run `Talabat.java` (`F6`).
   - **Flyway Migrations (Bonus 1)**: Run `FlywayRunner.java` (`Shift+F6`).
   - **Update & Delete Operations (Bonus 2)**: Run `EntityOperations.java` (`Shift+F6`).
