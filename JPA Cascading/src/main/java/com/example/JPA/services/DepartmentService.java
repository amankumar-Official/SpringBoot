package com.example.JPA.services;

import com.example.JPA.model.Department;
import com.example.JPA.model.Student;
import com.example.JPA.repository.DepartmentRepository;
import com.example.JPA.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private DepartmentRepository departmentRepository;

    private StudentRepository studentRepository;

    public DepartmentService(
            DepartmentRepository departmentRepository,
            StudentRepository studentRepository
    ){
        this.departmentRepository = departmentRepository;
        this.studentRepository = studentRepository;
    }

    @Transactional
    public void createDepartment(Department department){
        Student s1 = new Student();
        s1.setName("Aditya");
        s1.setDepartment(department);

        Student s2 = new Student();
        s2.setName("Aman");
        s2.setDepartment(department);

        Student s3 = new Student();
        s3.setName("Abhi");
        s3.setDepartment(department);

        Student s4 = new Student();
        s4.setName("Anjali");
        s4.setDepartment(department);

        Student s5 = new Student();
        s5.setName("Ravi");
        s5.setDepartment(department);

//        department.getStudents().addAll(List.of(s1, s2, s3, s4, s5));

        departmentRepository.save(department);
//        studentRepository.save(s1);
//        studentRepository.save(s2);
//        studentRepository.save(s3);
//        studentRepository.save(s4);
//        studentRepository.save(s5);
    }
    @Transactional
    public void removeDepartment(Long dept_id){

        Department department =
                departmentRepository.findById(dept_id);

        departmentRepository.removeDepartment(department);
    }
}
