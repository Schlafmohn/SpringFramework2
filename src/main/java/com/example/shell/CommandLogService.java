package com.example.shell;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.FileWriter;
import java.io.IOException;

@Service
public class CommandLogService {

    @Value("${app.command-log-path:spring-shell.log}")
    private String logPath;

    public void log(String commandLine) {
        long epoch = System.currentTimeMillis();
        String line = epoch + ":" + commandLine + System.lineSeparator();

        try (FileWriter fw = new FileWriter(logPath, true)) {
            fw.write(line);
        } catch (IOException e) {
            System.out.println("[warn] Cannot write command log to " + logPath + ": " + e.getMessage());
        }
    }
}
