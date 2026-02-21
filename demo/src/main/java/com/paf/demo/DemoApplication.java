package com.paf.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    // Task 1: Root endpoint (Practical 3)
    @GetMapping("/")
    public String rootEndpoint() {
        return "Hello world!";
    }

    // Task 2: Hello endpoint with Query Parameter (Practical 3 Self-Guided)
    @GetMapping("/hello")
    public String sayHello(@RequestParam(value = "name", defaultValue = "Guest") String name) {
        return "Hello " + name + "!";
    }

    // Task 3: Greet endpoint with Path Variable and Query Parameter (Extension Sheet)
    @GetMapping("/greet/{name}")
    public String customGreeting(
            @PathVariable("name") String name, 
            @RequestParam(value = "message", required = false) String message) {
        
        if (message != null && !message.isEmpty()) {
            return "Hello " + name + "! " + message + "!";
        }
        return "Hello " + name + "! Welcome to Spring Boot!";
    }
}