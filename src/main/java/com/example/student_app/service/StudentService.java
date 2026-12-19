package com.example.student_app.service;

import com.example.student_app.model.Student;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private final List<Student> students = new ArrayList<>();
    
    private int nextId = 1;

    // Add student
    public Student addStudent(Student student) {

        student.setId(nextId++);

        students.add(student);

        return student;
    }

    // View all students
    public List<Student> getAllStudents() {

        return students;
    }

    // Search student by ID
    public Student getStudentById(int id) {

        for (Student student : students) {

            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }

    // Delete student
    public boolean deleteStudent(int id) {

        return students.removeIf(
            student -> student.getId() == id
        );
    }
}