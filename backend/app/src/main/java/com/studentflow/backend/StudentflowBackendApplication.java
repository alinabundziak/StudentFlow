package com.studentflow.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.studentflow")
public class StudentflowBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentflowBackendApplication.class, args);
    }
}
