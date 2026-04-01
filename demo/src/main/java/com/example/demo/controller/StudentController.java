package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @GetMapping("/greeting")
    public String getGreeting() {
        return "{\"message\": \"Hello Student! Welcome to the Demo.\"}";
    }
}
