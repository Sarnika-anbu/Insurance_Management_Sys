package com.insurance.insurance.service;

import com.insurance.insurance.model.User;
import java.util.List;

public interface UserService {
    List<User> getAllUsers();
    User saveUser(User user);
    User getUserById(Long id);
    void deleteUser(Long id);
}