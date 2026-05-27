package com.quizsystem.securequiz;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.quizsystem.securequiz")
public class SecurequizApplication {

    public static void main(String[] args) {

        SpringApplication.run(SecurequizApplication.class, args);
    }
}