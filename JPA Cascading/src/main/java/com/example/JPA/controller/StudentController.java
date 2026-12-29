package com.example.JPA.controller;

import com.example.JPA.model.Student;
import com.example.JPA.services.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/students")
public class StudentController {

    StudentService studentServices;

    public StudentController(StudentService studentServices){
        this.studentServices = studentServices;
    }

    @PostMapping
    public ResponseEntity<String> createStudent(
            @RequestBody Student student){

        studentServices.createStudent(student);
        return ResponseEntity.ok("DONE");
    }
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(
            @PathVariable Long id){

        Student student = studentServices.fetchStudentById(id);
        return ResponseEntity.ok(student);
    }
}