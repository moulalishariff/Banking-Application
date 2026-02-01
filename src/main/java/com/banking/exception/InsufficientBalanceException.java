package com.banking.exception;

/**
 * Exception thrown when account has insufficient balance for transaction
 */
public class InsufficientBalanceException extends RuntimeException {
    
    public InsufficientBalanceException(String message) {
        super(message);
    }
    
    public InsufficientBalanceException(Long accountNo, Double balance, Double amount) {
        super(String.format("Insufficient balance in account %d. Available: %.2f, Required: %.2f", 
            accountNo, balance, amount));
    }
}
