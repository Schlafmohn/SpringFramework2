package com.example.events;

import com.example.entities.Student;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class StudentCreatedEvent {

    private final Student student;
}
