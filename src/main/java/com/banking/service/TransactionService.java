package com.banking.service;

import com.banking.entity.Transaction;

import java.time.LocalDate;
import java.util.List;

/**
 * Service interface for Transaction operations
 */
public interface TransactionService {
    
    /**
     * Deposit money into account
     */
    String deposit(Double amount, Long accountId);
    
    /**
     * Withdraw money from account
     */
    String withdraw(Double amount, Long accountId);
    
    /**
     * Transfer money between accounts
     */
    String transferAmount(Long sourceAccountId, Long targetAccountId, Double amount);
    
    /**
     * Get all transactions
     */
    List<Transaction> getAllTransactions();
    
    /**
     * Get transactions between dates for a specific account
     */
    List<Transaction> getTransactionsBetweenDates(Long accountId, LocalDate startDate, LocalDate endDate);
}
