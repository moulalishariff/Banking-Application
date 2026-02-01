package com.banking.service;

import com.banking.entity.Account;

import java.util.List;

/**
 * Service interface for Account operations
 */
public interface AccountService {
    
    /**
     * Add a new account
     */
    Account addAccount(Account account);
    
    /**
     * Get account details by account ID
     */
    Account getAccountDetailById(Long accountId);
    
    /**
     * Get all accounts
     */
    List<Account> getAllAccounts();
    
    /**
     * Get all accounts by customer ID
     */
    List<Account> getAccountsByCustId(Long customerId);
    
    /**
     * Update account details
     */
    Account updateAccount(Account account);
    
    /**
     * Delete account by ID
     */
    void deleteAccount(Long accountId);
    
    /**
     * Get account balance
     */
    Double getAccountBalance(Long accountId);
    
    /**
     * Verify if account exists
     */
    boolean verifyAccountExists(Long accountId);
    
    /**
     * Freeze account
     */
    String freezeAccount(Long accountId);
    
    /**
     * Unfreeze account
     */
    String unfreezeAccount(Long accountId);
}
