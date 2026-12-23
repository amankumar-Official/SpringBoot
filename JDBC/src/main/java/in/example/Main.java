package in.example;

import in.example.repository.StudentRepository;

public class Main {
    public static void main(String[] args) {

        StudentRepository studentRepository = new StudentRepository();


//        studentRepository.createStudent(new Student("Rohan", "rohan@gmail.com", 21));

//        studentRepository.updateStudent(
//                new Student("Ravi", "ravi@gmail.com", 26),10L);

//        studentRepository.deleteStudent(10L);

//        studentRepository.getStudentById(11L);

        studentRepository.getStudents();

    }
}