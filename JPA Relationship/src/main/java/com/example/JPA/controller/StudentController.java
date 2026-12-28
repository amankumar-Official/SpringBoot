package com.example.JPA.controller;

import com.example.JPA.model.Student;
import com.example.JPA.services.StudentServices;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/students")
public class StudentController {

    StudentServices studentServices;

    public StudentController(StudentServices studentServices){
        this.studentServices = studentServices;
    }

    @PostMapping("/{deptId}")
    public ResponseEntity<String> createStudent(
            @RequestBody Student student,
            @PathVariable Long deptId){

        studentServices.createStudent(student, deptId);
        return ResponseEntity.ok("DONE");
    }

    @PostMapping("/withDepartment")
    public ResponseEntity<String> createStudent(
            @RequestBody Student student,
            @RequestParam String deptName){

        studentServices.createStudent(student, deptName);
        return ResponseEntity.ok("DONE");
    }
}