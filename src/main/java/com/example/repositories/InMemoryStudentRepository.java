package com.example.repositories;

import com.example.entities.Student;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryStudentRepository implements StudentRepository {

    private final Map<Long, Student> storage = new HashMap<>();

    private long sequency = 0;

    @Override
    public Student save(Student student) {
        if (student.getId() == null) {
            student.setId(++sequency);
        }

        storage.put(sequency, student);
        return student;
    }

    @Override
    public Collection<Student> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public boolean deleteById(Long id) {
        return storage.remove(id) != null;
    }

    @Override
    public void deleteAll() {
        storage.clear();
    }
}
