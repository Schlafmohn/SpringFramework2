package com.example.listeners;

import com.example.events.StudentCreatedEvent;
import com.example.events.StudentDeletedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class StudentEventListeners {

    @EventListener
    public void onStudentCreated(StudentCreatedEvent event) {
        System.out.println("[event] Created student: " + event.getStudent());
    }

    @EventListener
    public void onStudentDeleted(StudentDeletedEvent event) {
        System.out.println("[event] Deleted student id: " + event.getStudentId());
    }
}
