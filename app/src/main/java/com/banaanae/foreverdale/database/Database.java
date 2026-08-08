package com.banaanae.foreverdale.database;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class Database {
    private static HikariDataSource dataSource;

    public static void init() {
        HikariConfig config = new HikariConfig();

        config.setJdbcUrl(
                "jdbc:postgresql://localhost:5432/dev"
        );
        config.setUsername("postgres");
        config.setPassword("@*y&gnPsz&5nj%q!4L&vLqHvAfFpeDqW!9NnEi&AR3uQr4#PNP");

        config.setMaximumPoolSize(10);

        // Fail fast if PostgreSQL cannot be reached.
        config.setConnectionTimeout(5000);

        dataSource = new HikariDataSource(config);
    }

    public static Connection getConnection() throws SQLException {
        if (dataSource == null) {
            throw new IllegalStateException("Database has not been initialized.");
        }

        return dataSource.getConnection();
    }

    public static DataSource getDataSource() {
        return dataSource;
    }

    public static void shutdown() {
        if (dataSource != null) {
            dataSource.close();
        }
    }
}