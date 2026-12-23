package in.example.repository;

import in.example.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentRepository {

    String url = "jdbc:mysql://localhost:3306/student_db";
    String username = "root";
    String password = "A bhi00";

    public void createStudent(Student student) {
        String sql = """
                INSERT INTO students(name, email, age)
                VALUES(?, ?, ?)
                """;
        try (Connection connection = DriverManager.getConnection(url, username, password);

             PreparedStatement preparedStatement =
                     connection.prepareStatement(sql);
        ) {

            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setInt(3, student.getAge());

            int rowAffected = preparedStatement.executeUpdate();

            if (rowAffected == 1) {
                System.out.println("User created successfully");
            } else {
                System.out.println("Failed to create user");
            }

        } catch (Exception e) {
            System.out.println("Failed to establish database connection");
            e.printStackTrace();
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

        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement preparedStatement =
                     connection.prepareStatement(sql)
        ) {

            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setInt(3, student.getAge());
            preparedStatement.setLong(4, id);

            int rowAffected = preparedStatement.executeUpdate();
            if (rowAffected == 1) {
                System.out.println("User updated successfully");
            } else {
                System.out.println("Failed to update user");
            }

        } catch (Exception e) {
            System.out.println("Failed to establish database connection");
            e.printStackTrace();
        }
    }

    public void deleteStudent(Long id) {

        String sql = """
                DELETE FROM students WHERE id = ?
                """;
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement preparedStatement =
                     connection.prepareStatement(sql)
        ) {

            preparedStatement.setLong(1, id);

            int rowAffected = preparedStatement.executeUpdate();
            if (rowAffected == 1) {
                System.out.println("User deleted successfully");
            } else {
                System.out.println("Failed to delete user");
            }

        } catch (Exception e) {
            System.out.println("Failed to establish database connection");
            e.printStackTrace();
        }

    }

    public void getStudentById(Long id) {
        String sql = """
                SELECT id, name, email, age FROM students
                WHERE id = ?
                """;

        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement preparedStatement =
                     connection.prepareStatement(sql)
        ) {

            preparedStatement.setLong(1, id);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    Student student = mapRow(resultSet);
                    System.out.println(student);
                }
            }

        } catch (Exception e) {
            System.out.println("Failed to establish database connection");
            e.printStackTrace();
        }
    }

    public void getStudents() {
        String sql = """
                SELECT id, name, email, age FROM students
                """;

        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement preparedStatement =
                     connection.prepareStatement(sql)
        ) {

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                List<Student> studentsList = new ArrayList<>();

                while (resultSet.next()) {
                    Student student = mapRow(resultSet);
                    studentsList.add(student);
                    System.out.println(student);
                }
            }

        } catch (Exception e) {
            System.out.println("Failed to establish database connection");
            e.printStackTrace();
        }
    }
    public void completeCRUD() {
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();

            String sql = "SELECT id, name, email, age FROM students WHERE id = 10";

            boolean result = statement.execute(sql);

            if (result) {
                ResultSet resultSet = statement.getResultSet();
            } else {
                int resultCount = statement.getUpdateCount();
                System.out.println("Number of rows affected: " + resultCount);
            }

            connection.close();
        } catch (Exception e) {
            System.out.println("Failed to establish database connection");
            e.printStackTrace();
        }
    }

    private Student mapRow(ResultSet resultSet) throws SQLException {
        Student student = new Student();

        student.setId(resultSet.getLong("id"));
        student.setName(resultSet.getString("name"));
        student.setEmail(resultSet.getString("email"));
        student.setAge(resultSet.getInt("age"));
        return student;
    }
}
