package com.example.SpringJDBC.repository;

import com.example.SpringJDBC.model.Student;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepository {

    private JdbcTemplate jdbcTemplate;

//    private StudentRowMapper studentRowMapper = new StudentRowMapper();

    private RowMapper<Student> rowMapper =
            new BeanPropertyRowMapper<>(Student.class);

    public StudentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void createStudent(Student student) {
        String sql = """
                INSERT INTO students(name, email, age)
                VALUES(?, ?, ?)
                """;

        int rowAffected = jdbcTemplate.update(sql,
                student.getName(),
                student.getEmail(),
                student.getAge()
        );

        if (rowAffected == 1) {
            System.out.println("User created successfully");
        } else {
            System.out.println("Failed to create user");
        }
    }

    public void updateStudent(Student student, Long id) {
        String sql = """
                UPDATE students
                SET name = ?,
                    email = ?,
                    age = ?
                WHERE id = ?
                """;

        int rowAffected = jdbcTemplate.update(sql,
                student.getName(),
                student.getEmail(),
                student.getAge(),
                id
        );

        if (rowAffected == 1) {
            System.out.println("User updated successfully");
        } else {
            System.out.println("Failed to update user");
        }
    }

    public void deleteStudent(Long id) {

        String sql = """
                DELETE FROM students WHERE id = ?
                """;

        int rowAffected = jdbcTemplate.update(sql, id);

        if (rowAffected == 1) {
            System.out.println("User deleted successfully");
        } else {
            System.out.println("Failed to delete user");
        }

    }

    public Student getStudentById(Long id) {
        String sql = """
                SELECT id, name, email, age FROM students
                WHERE id = ?
                """;

        return jdbcTemplate.queryForObject(sql,
//                studentRowMapper,
                rowMapper,
                id);
    }

    public List<Student> getStudents() {
        String sql = """
                SELECT id, name, email, age FROM students
                """;

        List<Student> students = jdbcTemplate.query(
//                sql, studentRowMapper);
                sql, rowMapper);

        return students;
    }

}