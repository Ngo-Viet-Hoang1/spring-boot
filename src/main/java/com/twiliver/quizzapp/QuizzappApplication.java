package com.twiliver.quizzapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class QuizzappApplication {

    public static void main(String[] args) {
        SpringApplication.run(QuizzappApplication.class, args);
    }
}
