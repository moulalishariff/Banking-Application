package com.banking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application class for Banking Application
 * 
 * @author Banking App Team
 * @version 1.0.0
 */
@SpringBootApplication
public class BankingApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(BankingApplication.class, args);
        System.out.println("==================================================");
        System.out.println("    Banking Application Started Successfully!     ");
        System.out.println("    Server is running on: http://localhost:8080   ");
        System.out.println("    API Base URL: http://localhost:8080/api       ");
        System.out.println("==================================================");
    }
}
