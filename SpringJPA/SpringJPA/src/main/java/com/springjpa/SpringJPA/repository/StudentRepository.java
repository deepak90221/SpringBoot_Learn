package com.springjpa.SpringJPA.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springjpa.SpringJPA.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
	Student findByName(String name);

}
