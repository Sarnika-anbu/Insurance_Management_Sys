package com.insurance.insurance.service.impl;

import com.insurance.insurance.model.User;
import com.insurance.insurance.repository.UserRepository;
import com.insurance.insurance.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<User> getAllUsers() {
        List<User> users = userRepository.findAll();
        System.out.println("📊 Retrieved " + users.size() + " users from database");
        return users;
    }

    @Override
    public User saveUser(User user) {
        System.out.println("💾 Saving user to database: " + user.getName());
        try {
            User savedUser = userRepository.save(user);
            System.out.println("✅ User saved with ID: " + savedUser.getId());
            return savedUser;
        } catch (Exception e) {
            System.out.println("❌ Database save error: " + e.getMessage());
            throw e;
        }
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteUser(Long id) {

    }
}