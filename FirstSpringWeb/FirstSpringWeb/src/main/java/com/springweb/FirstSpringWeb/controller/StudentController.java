package com.springweb.FirstSpringWeb.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.springweb.FirstSpringWeb.model.Student;
import com.springweb.FirstSpringWeb.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // GET
    @GetMapping
    public List<Student> getAll() {
        return service.getStudents();
    }

    // POST
    @PostMapping
    public Student add(@RequestBody Student student) {
        return service.addStudent(student);
    }

    // PUT
    @PutMapping("/{id}")
    public Student update(@PathVariable int id,
                          @RequestBody Student student) {
        return service.updateStudent(id, student);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        boolean removed = service.deleteStudent(id);
        return removed ? "Deleted successfully" : "Student not found";
    }
}
