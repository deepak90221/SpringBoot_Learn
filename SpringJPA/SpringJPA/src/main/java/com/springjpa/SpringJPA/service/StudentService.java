package com.springjpa.SpringJPA.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springjpa.SpringJPA.entity.Student;
import com.springjpa.SpringJPA.repository.StudentRepository;

@Service
public class StudentService {
	@Autowired
	private StudentRepository repo;
	
	
	//create
	public Student saveStudent(Student student) {
		return repo.save(student);
	}
	
	//read-all
	public List<Student> getAllStudents(){
		return repo.findAll();
	}
	
	//update
	public Student updateStudent(Long id, Student newStudent){
        Student existing = repo.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(newStudent.getName());
            existing.setAge(newStudent.getAge());
            return repo.save(existing);
        }
        return null;
    }
		
	//delete
	public void deleteStudent(Long id) {
		repo.deleteById(id);
	}
	
	
	

}
