package service.impl;

import models.Student;
import service.StudentService;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StudentServiceImpl implements StudentService {

    private final List<Student> students = new ArrayList<>();

    @Override
    public void createStudent(Student student) {
        students.add(student);
        System.out.println("Student kochuldu" + student.getFirstName());
    }
    @Override
    public Student getStudentById(Long id) {
        return students.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    @Override
    public List<Student> getAllStudents() {
        return students;
    }

    @Override
    public void updateStudent(Long id, Student newStudent) {
        for (int i = 0; i < students.size(); i++){
            if(students.get(i).getId().equals(id)){
                students.set(i,newStudent);
                System.out.println("Student almachti" + newStudent.getFirstName());
                return;
            }
        }
        System.out.println("Student jok!");
    }

    @Override
    public void deleteStudent(Long id) {
        students.removeIf(s -> s.getId().equals(id));
        System.out.println("Student jok");
    }

    @Override
    public List<Student> sortByName() {
        return students.stream().sorted
                (Comparator.comparing
                (Student::getFirstName))
                .toList();
    }

    @Override
    public List<Student> sortByPoint() {
        return students.stream().sorted
                (Comparator.comparing(Student::getPoint)
                .reversed()).toList();
    }

    @Override
    public List<Student> sortByGroup() {
        return students.stream().sorted
                (Comparator.comparing(Student::getGroup))
                .toList();
    }
}
