package com.UserPageDemo.UserDemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.UserPageDemo.UserDemo.model.User;

public interface UserRepository extends JpaRepository<User, Long>{
    User findByEmail(String email);

}
