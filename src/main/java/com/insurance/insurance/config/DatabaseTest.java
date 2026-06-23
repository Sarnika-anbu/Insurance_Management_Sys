package com.insurance.insurance.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import javax.sql.DataSource;

@Component
public class DatabaseTest implements CommandLineRunner {

    @Autowired
    private DataSource dataSource;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void run(String... args) throws Exception {
        try {
            // Test database connection
            System.out.println("=== DATABASE CONNECTION TEST ===");
            System.out.println("Database URL: " + dataSource.getConnection().getMetaData().getURL());
            System.out.println("Database User: " + dataSource.getConnection().getMetaData().getUserName());

            // Test if we can query the database
            String result = jdbcTemplate.queryForObject("SELECT DATABASE()", String.class);
            System.out.println("Connected to database: " + result);

            // Check if tables exist
            try {
                jdbcTemplate.queryForObject("SELECT COUNT(*) FROM users", Integer.class);
                System.out.println("✅ Users table exists");
            } catch (Exception e) {
                System.out.println("❌ Users table does not exist");
            }

            System.out.println("=== DATABASE TEST COMPLETE ===");
        } catch (Exception e) {
            System.out.println("❌ DATABASE CONNECTION FAILED: " + e.getMessage());
        }
    }
}