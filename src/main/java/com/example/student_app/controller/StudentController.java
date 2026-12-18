package com.example.student_app.controller;

import com.example.student_app.model.Student;
import com.example.student_app.service.StudentService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // Add student
    @PostMapping
    public Student addStudent(@RequestBody Student student) {

        return service.addStudent(student);
    }

    // View all students
    @GetMapping
    public List<Student> getAllStudents() {

        return service.getAllStudents();
    }

    // Search student
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {

        return service.getStudentById(id);
    }

    // Delete student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {

        boolean deleted = service.deleteStudent(id);

        if (deleted) {
            return "Student deleted successfully";
        }

        return "Student not found";
    }
}