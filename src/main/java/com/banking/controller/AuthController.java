package com.banking.controller;

import com.banking.dto.LoginDto;
import com.banking.dto.RegisterDto;
import com.banking.entity.Customer;
import com.banking.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for authentication operations (register and login)
 */
@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    
    @Autowired
    private CustomerService customerService;
    
    /**
     * Register a new user
     * POST /api/auth/register
     */
    @PostMapping("/register")
    public ResponseEntity<Customer> register(@Valid @RequestBody RegisterDto registerDto) {
        Customer customer = customerService.register(registerDto);
        return new ResponseEntity<>(customer, HttpStatus.CREATED);
    }
    
    /**
     * Login a user
     * POST /api/auth/login
     */
    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginDto loginDto) {
        String response = customerService.login(loginDto);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
