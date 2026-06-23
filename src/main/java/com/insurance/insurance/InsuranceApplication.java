package com.insurance.insurance;

import com.insurance.insurance.model.User;
import com.insurance.insurance.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InsuranceApplication implements CommandLineRunner {

    @Autowired
    private UserService userService;

    public static void main(String[] args) {
        SpringApplication.run(InsuranceApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("🚀 Application started - testing database connection...");

        // Test if we can save a user directly
        try {
            User testUser = new User();
            testUser.setName("Test User");
            testUser.setEmail("test@example.com");
            testUser.setPhone("000-000-0000");

            User savedUser = userService.saveUser(testUser);
            System.out.println("✅ Database test: User saved with ID: " + savedUser.getId());
        } catch (Exception e) {
            System.out.println("❌ Database test failed: " + e.getMessage());
        }
    }
}