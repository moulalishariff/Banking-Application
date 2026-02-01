package com.banking.exception;

/**
 * Exception thrown when attempting to register a customer that already exists
 */
public class CustomerFoundException extends RuntimeException {
    
    public CustomerFoundException(String message) {
        super(message);
    }
}
