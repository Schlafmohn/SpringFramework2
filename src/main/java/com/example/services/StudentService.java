package com.example.services;

import com.example.entities.Student;
import com.example.events.StudentCreatedEvent;
import com.example.events.StudentDeletedEvent;
import com.example.repositories.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final ApplicationEventPublisher eventPublisher;

    public Student add(String firstName, String lastName, int age) {
        Student saved = studentRepository.save(Student.builder()
                .firstName(firstName)
                .lastName(lastName)
                .age(age)
                .build()
        );

        eventPublisher.publishEvent(new StudentCreatedEvent(saved));
        return saved;
    }

    public List<Student> getAll() {
        return (List<Student>) studentRepository.findAll();
    }

    public boolean delete(long studentId) {
        boolean deleted = studentRepository.deleteById(studentId);

        if (deleted) {
            eventPublisher.publishEvent(new StudentDeletedEvent(studentId));
        }

        return deleted;
    }

    public void clear() {
        studentRepository.deleteAll();
    }
}
