package com.klef.fsad.exam;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * SupplierOrderApplication - KLEF FSAD Exam
 * Main entry point for the Spring Boot application.
 *
 * Database : fsadexam (MySQL)
 * Base Package : com.klef.fsad.exam
 */
@SpringBootApplication
public class SupplierOrderApplication {

    public static void main(String[] args) {
        SpringApplication.run(SupplierOrderApplication.class, args);
        System.out.println("========================================");
        System.out.println("  SupplierOrder App Started Successfully");
        System.out.println("  Base URL: http://localhost:8080");
        System.out.println("========================================");
    }
}
