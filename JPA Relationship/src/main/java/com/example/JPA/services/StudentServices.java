package com.example.JPA.services;

import com.example.JPA.model.Department;
import com.example.JPA.model.Student;
import com.example.JPA.repository.DepartmentRepository;
import com.example.JPA.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class StudentServices {

    StudentRepository studentRepository;

    DepartmentRepository departmentRepository;

    public StudentServices(StudentRepository studentRepository,
                           DepartmentRepository departmentRepository) {
        this.studentRepository = studentRepository;
        this.departmentRepository = departmentRepository;
    }

    @Transactional
    public void createStudent(Student student, Long deptId){
        Department department =
                departmentRepository.getDepartmentById(deptId);

        student.setDepartment(department);
        department.getStudents().add(student);

        studentRepository.save(student);
    }

    @Transactional
    public void createStudent(Student student, String deptName){

        Department department = new Department();
        department.setName(deptName);

        student.setDepartment(department);
        department.getStudents().add(student);

        departmentRepository.save(department);
        studentRepository.save(student);
    }
}
