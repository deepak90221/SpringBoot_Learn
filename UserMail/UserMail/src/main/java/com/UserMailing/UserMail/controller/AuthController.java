package com.UserMailing.UserMail.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.UserMailing.UserMail.model.User;
import com.UserMailing.UserMail.repository.UserRepository;


@RestController
@RequestMapping("/auth")
@CrossOrigin(origins="http://localhost:5173")
public class AuthController {

@Autowired
UserRepository repo;

@PostMapping("/register")
public User register(@RequestBody User user){

user.setStatus("PENDING");

return repo.save(user);

}

@PostMapping("/login")
public User login(@RequestBody User user){

User existing = repo.findByEmail(user.getEmail());

if(existing!=null && existing.getPassword().equals(user.getPassword())){
return existing;
}

return null;

}

}