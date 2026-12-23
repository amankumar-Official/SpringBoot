package com.example.SpringJDBC.services;

import com.example.SpringJDBC.model.Student;
import com.example.SpringJDBC.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServices {

    StudentRepository studentRepository;

    public StudentServices(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void createStudent(Student student) {
        studentRepository.createStudent(student);
    }

    public void updateStudent(Student student) {
        studentRepository.updateStudent(student, student.getId());
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteStudent(id);
    }

    public Student getStudentById(Long id) {
        return studentRepository.getStudentById(id);
    }

    public List<Student> getAllStudents() {
        return studentRepository.getStudents();
    }

}
