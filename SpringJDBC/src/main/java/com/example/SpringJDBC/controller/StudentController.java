package com.example.SpringJDBC.controller;

import com.example.SpringJDBC.model.Student;
import com.example.SpringJDBC.services.StudentServices;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @PutMapping
    public ResponseEntity<String> updateStudent(@RequestBody Student student) {
        studentServices.updateStudent(student);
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

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentServices.getAllStudents();
        return ResponseEntity.ok(students);
    }

}
