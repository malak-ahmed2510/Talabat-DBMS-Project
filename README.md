# Talabat - DBMS Project (Phase 2)

## Project Overview
A Database Management System project inspired by the **Talabat** food delivery application (Team 139).

## Technologies
- Java (JDK 25)
- Hibernate ORM (`6.4.0.Final`)
- Jakarta Persistence API (`3.1.0`)
- PostgreSQL (`42.6.0` JDBC Driver)
- Maven
- NetBeans IDE

## Project Structure
- `src/main/java/com/talabat/entity/`: Existing JPA entity classes and composite-ID classes (preserved; review changes through pull requests).
- `src/main/java/com/talabat/main/Talabat.java`: Existing main entry point for Hibernate execution and data seeding (preserved).
- `src/main/java/com/talabat/service/EntityOperations.java`: Starter location for the Phase 2 update/delete bonus methods.
- `src/main/resources/META-INF/persistence.xml`: JPA / Hibernate & PostgreSQL configuration (`TalabatPU`).
- `src/main/resources/db/migration/`: Flyway migration scripts (add only after agreeing on a safe baseline strategy).
- `database/`: SQL scripts (views, materialized views, procedures, functions, schema).
- `docs/`: Project documentation, ERD, and screenshots.

---

## Team Setup Instructions (Important!)

Because each team member connects to their **own local PostgreSQL** (`localhost`), the database is **separate on each machine**. Follow these steps after pulling the repository:

1. **Avoid Arabic Characters in Project Path**:
   - Make sure the cloned project folder path contains **only English characters** (for example: `C:\Projects\Talabat-DBMS-Project`).
   - Do **not** place it inside folders like `OneDrive\المستندات`, as NetBeans' `exec-maven-plugin` fails with `ClassNotFoundException` when the classpath contains non-ASCII characters.

2. **Create the Local Database in pgAdmin**:
   - Open **pgAdmin** and create a new PostgreSQL database named:
     ```sql
     CREATE DATABASE talabat;
     ```

3. **Set Your Local PostgreSQL Password**:
   - Open `src/main/resources/META-INF/persistence.xml`.
   - Replace `YOUR_POSTGRES_PASSWORD` with your own local PostgreSQL password:
     ```xml
     <property name="jakarta.persistence.jdbc.password" value="YOUR_POSTGRES_PASSWORD"/>
     ```
   - *(Do not commit your personal password to GitHub if the repository is public.)*

4. **Implement Entities & Run in NetBeans**:
   - Open the project in **NetBeans IDE** as a Maven project.
   - Implement the JPA annotations (`@Entity`, `@Table`, `@Id`, `@Column`, relationships) inside `com.talabat.entity.*` and data seeding in `Talabat.java`.
   - Note: `persistence.xml` already registers all 15 entity classes and uses `hibernate.hbm2ddl.auto=update` (so existing data is preserved across runs).

## Team
Faculty of Computers and Information Sciences  
Ain Shams University
