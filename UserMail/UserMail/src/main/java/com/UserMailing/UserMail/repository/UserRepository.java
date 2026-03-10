package com.UserMailing.UserMail.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.UserMailing.UserMail.model.User;

public interface UserRepository extends JpaRepository<User, Long>{
	User findByEmail(String email);

}
