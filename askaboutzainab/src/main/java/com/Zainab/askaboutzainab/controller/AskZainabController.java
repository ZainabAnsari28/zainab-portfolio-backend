package com.Zainab.askaboutzainab.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Zainab.askaboutzainab.Service.AskZainabService;

@RestController
@RequestMapping("/ask-zainab")
@CrossOrigin(origins = "*")
public class AskZainabController {

    @Autowired
    private AskZainabService askZainabService;

    @PostMapping
    public ResponseEntity<String> getAnswer(@RequestBody String query) {
        String answer = askZainabService.getAnswer(query);
        return ResponseEntity.ok(answer);
    }

    @GetMapping("/greet")
    public ResponseEntity<String> greetUser() {
        String greeting = "Hi! I'm Zainab's AI assistant. You can ask me anything about her skills, experience, education, projects, or services!";
        return ResponseEntity.ok(greeting);
    }
}
