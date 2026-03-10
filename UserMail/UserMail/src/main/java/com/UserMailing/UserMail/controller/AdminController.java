package com.UserMailing.UserMail.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.UserMailing.UserMail.model.User;
import com.UserMailing.UserMail.repository.UserRepository;
import com.UserMailing.UserMail.service.EmailService;

import java.util.List;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins="http://localhost:5173")
public class AdminController {

@Autowired
UserRepository repo;

@Autowired
EmailService emailService;

@GetMapping("/users")
public List<User> getUsers(){
return repo.findAll();
}

@PutMapping("/accept/{id}")
public String acceptUser(@PathVariable Long id){

	User user = repo.findById(id).orElse(null);
	if(user == null){
	    return "User Not Found";
	}
user.setStatus("ACCEPTED");

repo.save(user);

emailService.sendMail(
user.getEmail(),
"Application Approved",
"Congratulations! Your application has been accepted."
);

return "Accepted";

}

@PutMapping("/reject/{id}")
public String rejectUser(@PathVariable Long id){

	User user = repo.findById(id).orElse(null);
	if(user == null){
	    return "User Not Found";
	}
user.setStatus("REJECTED");

repo.save(user);

emailService.sendMail(
user.getEmail(),
"Application Rejected",
"Sorry, your application has been rejected."
);

return "Rejected";

}

@PutMapping("/pending/{id}")
public String pendingUser(@PathVariable Long id){

	User user = repo.findById(id).orElse(null);
	if(user == null){
	    return "User Not Found";
	}
user.setStatus("PENDING");

repo.save(user);

return "Pending";

}

}