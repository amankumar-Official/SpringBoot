package com.example.Hibernate.controller;

import com.example.Hibernate.model.Student;
import com.example.Hibernate.services.StudentServices;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    StudentServices studentServices;

    public StudentController(StudentServices studentServices) {
        this.studentServices = studentServices;
    }

    @PostMapping
    public ResponseEntity<String> createStudent(@RequestBody Student student) {
        studentServices.createStudent(student);
        return ResponseEntity.ok("DONE");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateStudent(
            @RequestBody Student student,
            @PathVariable Long id) {

        studentServices.updateStudent(student, id);
        return ResponseEntity.ok("DONE");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        studentServices.deleteStudent(id);
        return ResponseEntity.ok("DONE");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        Student student = studentServices.getStudentById(id);
        return ResponseEntity.ok(student);
    }

}
