package com.agroconnect.backend.controller;

import com.agroconnect.backend.model.DiscussionThread;
import com.agroconnect.backend.repository.ThreadRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/discussions")
public class DiscussionController {

    private final ThreadRepository threadRepository;

    public DiscussionController(ThreadRepository threadRepository) {
        this.threadRepository = threadRepository;
    }

    @GetMapping
    public ResponseEntity<List<DiscussionThread>> getAllThreads() {
        return ResponseEntity.ok(threadRepository.findAll());
    }

    @PostMapping
    public ResponseEntity<DiscussionThread> createThread(@RequestBody DiscussionThread thread) {
        return ResponseEntity.ok(threadRepository.save(thread));
    }
}
