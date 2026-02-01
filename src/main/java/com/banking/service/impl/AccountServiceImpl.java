package com.banking.service.impl;

import com.banking.entity.Account;
import com.banking.entity.Customer;
import com.banking.exception.AccountNotFoundException;
import com.banking.exception.CustomerNotFoundException;
import com.banking.exception.InvalidTransactionException;
import com.banking.repository.AccountRepository;
import com.banking.repository.CustomerRepository;
import com.banking.service.AccountService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementation of AccountService interface
 */
@Service
@Transactional
public class AccountServiceImpl implements AccountService {
    
    private static final Logger logger = LoggerFactory.getLogger(AccountServiceImpl.class);
    
    @Autowired
    private AccountRepository accountRepository;
    
    @Autowired
    private CustomerRepository customerRepository;
    
    @Override
    public Account addAccount(Account account) {
        logger.info("Adding new account for customer ID: {}", account.getCustomer().getCustomerId());
        
        // Verify customer exists
        Customer customer = customerRepository.findById(account.getCustomer().getCustomerId())
            .orElseThrow(() -> new CustomerNotFoundException(account.getCustomer().getCustomerId()));
        
        account.setCustomer(customer);
        
        if (account.getBalance() == null) {
            account.setBalance(0.0);
        }
        
        Account savedAccount = accountRepository.save(account);
        logger.info("Account created successfully with account number: {}", savedAccount.getAccountNo());
        return savedAccount;
    }
    
    @Override
    public Account getAccountDetailById(Long accountId) {
        logger.info("Fetching account details for account ID: {}", accountId);
        return accountRepository.findById(accountId)
            .orElseThrow(() -> new AccountNotFoundException(accountId));
    }
    
    @Override
    public List<Account> getAllAccounts() {
        logger.info("Fetching all accounts");
        return accountRepository.findAll();
    }
    
    @Override
    public List<Account> getAccountsByCustId(Long customerId) {
        logger.info("Fetching accounts for customer ID: {}", customerId);
        
        // Verify customer exists
        customerRepository.findById(customerId)
            .orElseThrow(() -> new CustomerNotFoundException(customerId));
        
        return accountRepository.findByCustomerId(customerId);
    }
    
    @Override
    public Account updateAccount(Account account) {
        logger.info("Updating account: {}", account.getAccountNo());
        
        Account existingAccount = accountRepository.findById(account.getAccountNo())
            .orElseThrow(() -> new AccountNotFoundException(account.getAccountNo()));
        
        if (account.getAccountType() != null) {
            existingAccount.setAccountType(account.getAccountType());
        }
        if (account.getBalance() != null) {
            existingAccount.setBalance(account.getBalance());
        }
        
        Account updatedAccount = accountRepository.save(existingAccount);
        logger.info("Account updated successfully: {}", updatedAccount.getAccountNo());
        return updatedAccount;
    }
    
    @Override
    public void deleteAccount(Long accountId) {
        logger.info("Deleting account: {}", accountId);
        
        Account account = accountRepository.findById(accountId)
            .orElseThrow(() -> new AccountNotFoundException(accountId));
        
        if (account.getBalance() > 0) {
            throw new InvalidTransactionException("Cannot delete account with positive balance. Current balance: " + account.getBalance());
        }
        
        accountRepository.delete(account);
        logger.info("Account deleted successfully: {}", accountId);
    }
    
    @Override
    public Double getAccountBalance(Long accountId) {
        logger.info("Fetching balance for account: {}", accountId);
        
        Account account = accountRepository.findById(accountId)
            .orElseThrow(() -> new AccountNotFoundException(accountId));
        
        return account.getBalance();
    }
    
    @Override
    public boolean verifyAccountExists(Long accountId) {
        logger.info("Verifying existence of account: {}", accountId);
        return accountRepository.existsByAccountNo(accountId);
    }
    
    @Override
    public String freezeAccount(Long accountId) {
        logger.info("Freezing account: {}", accountId);
        
        Account account = accountRepository.findById(accountId)
            .orElseThrow(() -> new AccountNotFoundException(accountId));
        
        if (account.isFrozen()) {
            return "Account is already frozen";
        }
        
        account.setFrozen(true);
        accountRepository.save(account);
        
        logger.info("Account frozen successfully: {}", accountId);
        return "Account frozen successfully";
    }
    
    @Override
    public String unfreezeAccount(Long accountId) {
        logger.info("Unfreezing account: {}", accountId);
        
        Account account = accountRepository.findById(accountId)
            .orElseThrow(() -> new AccountNotFoundException(accountId));
        
        if (!account.isFrozen()) {
            return "Account is not frozen";
        }
        
        account.setFrozen(false);
        accountRepository.save(account);
        
        logger.info("Account unfrozen successfully: {}", accountId);
        return "Account unfrozen successfully";
    }
}
