package com.example.shell;

import com.example.entities.Student;
import com.example.services.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;
import org.springframework.shell.standard.ShellOption;

import java.util.List;
import java.util.stream.Collectors;

@ShellComponent
@RequiredArgsConstructor
public class StudentCommands {

    private final StudentService studentService;
    private final CommandLogService logService;

    @ShellMethod(key = "add-student", value = "Add new student: add-student <first-name> <last-name> <age>")
    public String addStudent(@ShellOption String firstName, @ShellOption String lastName, @ShellOption int age) {
        logService.log("add-student " + firstName + " " + lastName + " " + age);

        if (age < 0 || age > 100) {
            return "Age must be between 0 and 100";
        }

        Student saved = studentService.add(firstName, lastName, age);
        return "Added: " + saved;
    }

    @ShellMethod(key = "view-students", value = "Print all students")
    public String viewStudents() {
        logService.log("view-students");
        List<Student> allStudents = studentService.getAll();

        if (allStudents.isEmpty()) {
            return "No students";
        }

        return allStudents.stream()
                .map(Student::toString)
                .collect(Collectors.joining(System.lineSeparator()));
    }

    @ShellMethod(key = "delete-student", value = "Delete student by id: delete-student <student-id>")
    public String deleteStudent(@ShellOption long studentId) {
        logService.log("delete-student " + studentId);

        boolean deleted = studentService.delete(studentId);
        return deleted ? "Deleted student id: " + studentId : "Student id: " + studentId + ", not found";
    }

    @ShellMethod(key = "clear-students", value = "Delete all students")
    public String clearStudents() {
        logService.log("clear-students");
        studentService.clear();
        return "All students cleared";
    }
}
