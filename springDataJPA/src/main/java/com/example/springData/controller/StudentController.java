package com.example.springData.controller;

import com.example.springData.model.Student;
import com.example.springData.services.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<String> createStudent(
            @RequestBody Student student){
        studentService.createStudent(student);
        return ResponseEntity.ok("Student created successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(
            @PathVariable Long id){
        Student student = studentService.fetchStudentById(id);
        return ResponseEntity.ok(student);
    }

    @GetMapping("name/{name}")
    public ResponseEntity<List<Student>> getStudentById(
            @PathVariable String name){
        List<Student> students = studentService.fetchAll(name);
        return ResponseEntity.ok(students);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateStudent(
            @RequestBody Student student,
            @PathVariable Long id){
        studentService.updateStudent(student, id);
        return ResponseEntity.ok("Student updated successfully");
    }
}
