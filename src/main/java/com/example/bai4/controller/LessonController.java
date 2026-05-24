package com.example.bai4.controller;

import com.example.bai4.service.LessonService;
import jakarta.validation.constraints.Min;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lessons")
public class LessonController {

    private final LessonService service;

    public LessonController(LessonService service) {
        this.service = service;
    }

    @GetMapping("/watch")
    public ResponseEntity<String> watchLesson(
            @RequestHeader("X-User") String user,
            @RequestParam @Min(1) Long lessonId) {
        String url = service.watchLesson(lessonId, user);
        return ResponseEntity.ok(url);
    }
}
