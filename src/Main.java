import models.Student;
import service.StudentService;
import service.impl.StudentServiceImpl;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        StudentService studentService = new StudentServiceImpl();


        studentService.createStudent(new Student(1L, "Aibek", "aibek@gmail.com", LocalDate.of(2005, 5, 12), 90.5, "Java16"));
        studentService.createStudent(new Student(2L, "Nuray", "nuray@gmail.com", LocalDate.of(2006, 3, 8), 85.0, "Java20"));
        studentService.createStudent(new Student(3L, "ernis", "ernis@gmail.com", LocalDate.of(2008, 2, 20), 95.2, "Java19"));

        System.out.println("\n=== Бардык студенттер ===");
        studentService.getAllStudents().forEach(System.out::println);

        System.out.println("\n=== Ат боюнча сорт ===");
        studentService.sortByName().forEach(System.out::println);

        System.out.println("\n=== Упай боюнча сорт ===");
        studentService.sortByPoint().forEach(System.out::println);

        System.out.println("\n=== Группа боюнча сорт ===");
        studentService.sortByGroup().forEach(System.out::println);

        System.out.println("\n=== Студентти жаңыртуу ===");
        studentService.updateStudent(2L, new Student(2L, "Nuray", "nurayNew@gmail.com", LocalDate.of(2006, 3, 8), 92.0, "Java19"));

        System.out.println("\n=== ID боюнча издөө ===");
        System.out.println(studentService.getStudentById(2L));

        System.out.println("\n=== Студентти өчүрүү ===");
        studentService.deleteStudent(1L);
        studentService.getAllStudents().forEach(System.out::println);
}
}