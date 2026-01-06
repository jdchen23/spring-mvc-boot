package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//This class sits in src/local, so it is NEVER included in the WAR.
@SpringBootApplication
public class LocalRunner {
    public static void main(String[] args) {
        // Runs the ProductionApp configuration using the Test Classpath
        SpringApplication.run(LocalRunner.class, args);
    }
}
