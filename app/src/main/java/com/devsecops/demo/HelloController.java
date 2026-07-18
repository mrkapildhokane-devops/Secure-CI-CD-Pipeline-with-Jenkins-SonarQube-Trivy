package com.devsecops.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Secure CI/CD DevSecOps Pipeline";
    }

    @GetMapping("/health")
    public String health() {
        return "Application is Healthy";
    }

}
