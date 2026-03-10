package com.springweb.FirstSpringWeb.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.springweb.FirstSpringWeb.model.Student;

@Service
public class StudentService {

    private final List<Student> students = new java.util.ArrayList<>();

    public StudentService() {
        students.add(new Student(1, "Deepak"));
        students.add(new Student(2, "Demo"));
    }
    //get
    public List<Student> getStudents() {
        return students;
    }
    //post
    public Student addStudent(Student student) {
        students.add(student);
        return student;
    }

    // PUT logic
    public Student updateStudent(int id, Student updated) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.setName(updated.getName());
                return s;
            }
        }
        return null;
    }

    // DELETE logic
    public boolean deleteStudent(int id) {
        return students.removeIf(s -> s.getId() == id);
    }
}
