package com.vovan.data.controller;

import com.vovan.data.Report;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RestController
@CrossOrigin(origins = "*")
public class ReportController {

    private List<Report> reports = new ArrayList<>();
    private static final String ADMIN_PASSWORD = "H90lea2FEbQc"; // ← ЕДИНЫЙ ПАРОЛЬ

    @PostMapping("/admin/check")
    public Map<String, Object> checkPassword(@RequestBody Map<String, String> body) {
        String userPassword = body.get("password");

        // Убираем пробелы
        if (userPassword != null) {
            userPassword = userPassword.trim();
        }

        Map<String, Object> response = new HashMap<>();
        response.put("success", ADMIN_PASSWORD.equals(userPassword));
        return response;
    }

    @GetMapping("/admin/reports")
    public ResponseEntity<?> getReports(@RequestHeader(value = "X-Password", required = false) String password) {
        // Убираем пробелы
        if (password != null) {
            password = password.trim();
        }

        if (password == null || !ADMIN_PASSWORD.equals(password)) {
            return ResponseEntity.status(401).body("Неверный пароль!");
        }
        return ResponseEntity.ok(reports);
    }

    @PostMapping("/reports")
    public Map<String, Object> addReport(@RequestBody Map<String, String> body) {
        String name = body.get("name");
        String text = body.get("text");

        Report newReport = new Report(
                reports.size() + 1,
                name,
                text,
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss"))
        );
        reports.add(newReport);

        Map<String, Object> response = new HashMap<>();
        response.put("ok", true);
        return response;
    }

    @DeleteMapping("/admin/reports/{id}")
    public ResponseEntity<?> deleteReport(@PathVariable int id, @RequestHeader(value = "X-Password", required = false) String password) {
        // Убираем пробелы
        if (password != null) {
            password = password.trim();
        }

        if (password == null || !ADMIN_PASSWORD.equals(password)) {
            return ResponseEntity.status(401).body("Неверный пароль!");
        }

        reports.removeIf(r -> r.getId() == id);

        Map<String, Object> response = new HashMap<>();
        response.put("ok", true);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/admin/reports/all")
    public ResponseEntity<?> deleteAllReport(@RequestHeader(value = "X-Password", required = false) String password) {
        // Убираем пробелы
        if (password != null) {
            password = password.trim();
        }

        if (password == null || !ADMIN_PASSWORD.equals(password)) {
            return ResponseEntity.status(401).body("Неверный пароль!");
        }

        reports.clear();
        Map<String, Object> response = new HashMap<>();
        response.put("ok", true);
        return ResponseEntity.ok(response);
    }
}