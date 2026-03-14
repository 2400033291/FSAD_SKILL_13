package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {

    @GetMapping("/api/message")
    public String message() {
        return "Hello from Spring Boot Backend!";
    }
}