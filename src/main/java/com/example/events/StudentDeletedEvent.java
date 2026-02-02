package com.example.events;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class StudentDeletedEvent {

    private final long studentId;
}
