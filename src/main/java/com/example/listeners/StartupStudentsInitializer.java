package com.example.listeners;

import com.example.services.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Random;

@Component
@RequiredArgsConstructor
public class StartupStudentsInitializer {

    @Value("${app.create-students-on-startup:true}")
    private boolean enabled;

    @Value("${app.startup-students-count:3}")
    private int count;

    private static final List<String> FIRST_NAMES = List.of("John", "Jane", "Alex", "Maria", "Ilya", "Olga");
    private static final List<String> LAST_NAMES = List.of("Doe", "Smith", "Brown", "Ivanov", "Petrova", "Taylor");

    private final StudentService studentService;

    private final Random random = new Random();

    @EventListener(ApplicationStartedEvent.class)
    public void onStarted() {
        if (!enabled) {
            System.out.println("[startup] Student creation on startup is disabled");
            return;
        }

        int safeCount = Math.max(0, Math.min(count, 100));

        for (int i = 0; i < safeCount; i++) {
            String firstName = FIRST_NAMES.get(random.nextInt(FIRST_NAMES.size()));
            String lastName = LAST_NAMES.get(random.nextInt(LAST_NAMES.size()));
            int age = 18 + random.nextInt(13);
            studentService.add(firstName, lastName, age);
        }

        System.out.println("[startup] Created " + safeCount + " students on startup");
    }
}
