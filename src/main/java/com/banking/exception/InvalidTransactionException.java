package com.banking.exception;

/**
 * Exception thrown for invalid transaction operations
 */
public class InvalidTransactionException extends RuntimeException {
    
    public InvalidTransactionException(String message) {
        super(message);
    }
}
