package com.insurance.insurance.controller;

import com.insurance.insurance.model.User;
import com.insurance.insurance.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public String listUsers(Model model) {
        System.out.println("📋 Users list page accessed");
        try {
            model.addAttribute("users", userService.getAllUsers());
            System.out.println("✅ Loaded users from database");
        } catch (Exception e) {
            System.out.println("❌ Error loading users: " + e.getMessage());
        }
        return "user/list";
    }

    @GetMapping("/new")
    public String showUserForm(Model model) {
        System.out.println("📝 User form page accessed");
        return "user/form";
    }

    // IMPORTANT: This matches the form action
    @PostMapping
    public String saveUser(@RequestParam String name,
                           @RequestParam String email,
                           @RequestParam String phone) {
        System.out.println("💾 Attempting to save user...");
        System.out.println("   Name: " + name);
        System.out.println("   Email: " + email);
        System.out.println("   Phone: " + phone);

        try {
            User user = new User();
            user.setName(name);
            user.setEmail(email);
            user.setPhone(phone);

            User savedUser = userService.saveUser(user);
            System.out.println("✅ User saved successfully with ID: " + savedUser.getId());

        } catch (Exception e) {
            System.out.println("❌ Error saving user: " + e.getMessage());
            e.printStackTrace();
        }

        return "redirect:/users";
    }
}