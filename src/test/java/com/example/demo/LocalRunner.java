package com.example.demo;

import org.springframework.boot.SpringApplication;

// This class sits in src/test, so it is NEVER included in the WAR.
public class LocalRunner {
    public static void main(String[] args) {
        // Runs the ProductionApp configuration using the Test Classpath
        SpringApplication.run(ProductionApp.class, args);
    }
}
