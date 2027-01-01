package com.example.springData.services;

import com.example.springData.model.Student;
import com.example.springData.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    StudentRepository studentRepository;

    public StudentService (StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public void createStudent(Student student){
        studentRepository.save(student);
    }

    public Student fetchStudentById(Long id){
        Optional<Student> studentOptional =
                studentRepository.findById(id);
        return studentOptional.get();
    }

    public List<Student> fetchAll(String name){

//        Sort sort = Sort.by("age").descending();

        Sort sort = Sort.by("name").and(
                Sort.by("age")
        );
        List<Student> studentList =
                studentRepository.findAll(sort);
        for (Student s : studentList){
            System.out.println(s);
        }
        return studentList;


//        Pageable pageable = PageRequest.of(0, 2);
//        Page<Student> pageList =
//                studentRepository.findAll(pageable);
//        for (Student s : pageList.getContent()){
//            System.out.println(s);
//        }
//        return pageList.getContent();
    }

    public void updateStudent(Student studentReq, Long id){
        Optional<Student> studentRes =
                studentRepository.findById(id);
        Student student = studentRes.get();

        student.setAge(studentReq.getAge());
        student.setName(studentReq.getName());

        studentRepository.save(student);
    }
}
