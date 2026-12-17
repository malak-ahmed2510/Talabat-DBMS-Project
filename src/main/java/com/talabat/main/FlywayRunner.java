package com.talabat.main;

import org.flywaydb.core.Flyway;

public class FlywayRunner {

    public static void main(String[] args) {
        Flyway flyway = Flyway.configure()
                .dataSource(
                        "jdbc:postgresql://localhost:5432/talabat_flyway",
                        "postgres",
                        "YOUR_POSTGRES_PASSWORD"
                )
                .locations("classpath:db/migration")
                .load();

        var result = flyway.migrate();
        System.out.println("Flyway migrations applied: " + result.migrationsExecuted);
    }
}
