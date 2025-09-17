package service;

import models.Student;

import java.util.List;

public interface StudentService {
    void createStudent(Student student);
    Student getStudentById(Long id);
    List<Student> getAllStudents();
    void updateStudent(Long id, Student newStudent);
    void deleteStudent(Long id);

    List<Student> sortByName();
    List<Student> sortByPoint();
    List<Student> sortByGroup();
}
