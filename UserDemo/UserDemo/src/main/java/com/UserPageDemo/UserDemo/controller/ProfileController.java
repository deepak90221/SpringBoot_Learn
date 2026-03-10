package com.UserPageDemo.UserDemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.UserPageDemo.UserDemo.model.User;
import com.UserPageDemo.UserDemo.repository.UserRepository;

import java.util.Optional;

@RestController
@CrossOrigin("http://localhost:5173")
@RequestMapping("/profile")
public class ProfileController {

    @Autowired
    private UserRepository userRepository;

    // 🔹 Get user by ID
    @GetMapping("/{id}")
    public User getProfile(@PathVariable Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // 🔹 Update profile
    @PutMapping("/{id}")
    public User updateProfile(@PathVariable Long id, @RequestBody User userDetails) {

        Optional<User> optionalUser = userRepository.findById(id);

        if (optionalUser.isPresent()) {

            User existingUser = optionalUser.get();

            existingUser.setName(userDetails.getName());
            existingUser.setEmail(userDetails.getEmail());

            if (userDetails.getPassword() != null && !userDetails.getPassword().isEmpty()) {
                existingUser.setPassword(userDetails.getPassword());
            }

            return userRepository.save(existingUser);
        }

        return null;
    }

    // 🔹 Delete own account
    @DeleteMapping("/{id}")
    public String deleteProfile(@PathVariable Long id) {
        userRepository.deleteById(id);
        return "Account Deleted Successfully";
    }
}