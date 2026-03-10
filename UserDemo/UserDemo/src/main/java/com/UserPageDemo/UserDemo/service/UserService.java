package com.UserPageDemo.UserDemo.service;

import com.UserPageDemo.UserDemo.model.User;
import com.UserPageDemo.UserDemo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User register(User user) {
        if (user.getRole() == null) {
            user.setRole("USER");
        }
        return userRepository.save(user);
    }

    public User login(String email, String password) {
        User user = userRepository.findByEmail(email);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        throw new RuntimeException("Invalid credentials");
    }

    // 🔹 Get all users (Admin)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // 🔹 Get single user
    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow();
    }

    // 🔹 Update user
    public User updateUser(Long id, User newUser) {
        User user = getUserById(id);
        user.setName(newUser.getName());
        user.setEmail(newUser.getEmail());
        return userRepository.save(user);
    }

    // 🔹 Delete user
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}