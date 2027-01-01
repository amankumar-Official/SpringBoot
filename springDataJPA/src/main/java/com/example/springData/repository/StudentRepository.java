package com.example.springData.repository;

import com.example.springData.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface StudentRepository
        extends JpaRepository<Student, Long> {

    Optional<Student> findByEmailLike(String pattern);

    //using only Repository instead of JpaRepository, we need to define save method explicitly
//    void save(Student student);
//    Optional<Student> findById(Long id);

    // simple query using SQL
//    @Query(value = """
//            select * from student
//            where email = :email
//            """, nativeQuery = true)
    // simple query using JPQL where Entity name is used instead of table name
    @Query(value = """
            select s from Student s 
            where s.email = :email
            """, nativeQuery = true)
    Optional<Student> findByEmail(@Param("email") String email);



}
