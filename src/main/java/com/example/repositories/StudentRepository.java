package com.example.repositories;

import com.example.entities.Student;

import java.util.Collection;

public interface StudentRepository {

    Student save(Student student);

    Collection<Student> findAll();

    boolean deleteById(Long id);

    void deleteAll();
}
