package com.banking.service.impl;

import com.banking.entity.Account;
import com.banking.entity.Transaction;
import com.banking.exception.AccountNotFoundException;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidTransactionException;
import com.banking.repository.AccountRepository;
import com.banking.repository.TransactionRepository;
import com.banking.service.TransactionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Implementation of TransactionService interface
 */
@Service
@Transactional
public class TransactionServiceImpl implements TransactionService {
    
    private static final Logger logger = LoggerFactory.getLogger(TransactionServiceImpl.class);
    
    @Autowired
    private TransactionRepository transactionRepository;
    
    @Autowired
    private AccountRepository accountRepository;
    
    @Override
    public String deposit(Double amount, Long accountId) {
        logger.info("Processing deposit of {} to account: {}", amount, accountId);
        
        if (amount <= 0) {
            throw new InvalidTransactionException("Deposit amount must be positive");
        }
        
        Account account = accountRepository.findById(accountId)
            .orElseThrow(() -> new AccountNotFoundException(accountId));
        
        if (account.isFrozen()) {
            throw new InvalidTransactionException("Cannot deposit to frozen account");
        }
        
        // Update balance
        account.setBalance(account.getBalance() + amount);
        accountRepository.save(account);
        
        // Create transaction record
        Transaction transaction = new Transaction();
        transaction.setReceiverAccount(account);
        transaction.setAmount(amount);
        transaction.setTransactionType("DEPOSIT");
        transaction.setStatus("SUCCESS");
        transaction.setDescription("Deposit to account " + accountId);
        transactionRepository.save(transaction);
        
        logger.info("Deposit successful. New balance: {}", account.getBalance());
        return "Deposit successful. New balance: " + account.getBalance();
    }
    
    @Override
    public String withdraw(Double amount, Long accountId) {
        logger.info("Processing withdrawal of {} from account: {}", amount, accountId);
        
        if (amount <= 0) {
            throw new InvalidTransactionException("Withdrawal amount must be positive");
        }
        
        Account account = accountRepository.findById(accountId)
            .orElseThrow(() -> new AccountNotFoundException(accountId));
        
        if (account.isFrozen()) {
            throw new InvalidTransactionException("Cannot withdraw from frozen account");
        }
        
        if (account.getBalance() < amount) {
            throw new InsufficientBalanceException(accountId, account.getBalance(), amount);
        }
        
        // Update balance
        account.setBalance(account.getBalance() - amount);
        accountRepository.save(account);
        
        // Create transaction record
        Transaction transaction = new Transaction();
        transaction.setSenderAccount(account);
        transaction.setAmount(amount);
        transaction.setTransactionType("WITHDRAW");
        transaction.setStatus("SUCCESS");
        transaction.setDescription("Withdrawal from account " + accountId);
        transactionRepository.save(transaction);
        
        logger.info("Withdrawal successful. New balance: {}", account.getBalance());
        return "Withdrawal successful. New balance: " + account.getBalance();
    }
    
    @Override
    public String transferAmount(Long sourceAccountId, Long targetAccountId, Double amount) {
        logger.info("Processing transfer of {} from account {} to account {}", 
            amount, sourceAccountId, targetAccountId);
        
        if (amount <= 0) {
            throw new InvalidTransactionException("Transfer amount must be positive");
        }
        
        if (sourceAccountId.equals(targetAccountId)) {
            throw new InvalidTransactionException("Cannot transfer to the same account");
        }
        
        Account sourceAccount = accountRepository.findById(sourceAccountId)
            .orElseThrow(() -> new AccountNotFoundException("Source account not found: " + sourceAccountId));
        
        Account targetAccount = accountRepository.findById(targetAccountId)
            .orElseThrow(() -> new AccountNotFoundException("Target account not found: " + targetAccountId));
        
        if (sourceAccount.isFrozen()) {
            throw new InvalidTransactionException("Source account is frozen");
        }
        
        if (targetAccount.isFrozen()) {
            throw new InvalidTransactionException("Target account is frozen");
        }
        
        if (sourceAccount.getBalance() < amount) {
            throw new InsufficientBalanceException(sourceAccountId, sourceAccount.getBalance(), amount);
        }
        
        // Update balances
        sourceAccount.setBalance(sourceAccount.getBalance() - amount);
        targetAccount.setBalance(targetAccount.getBalance() + amount);
        
        accountRepository.save(sourceAccount);
        accountRepository.save(targetAccount);
        
        // Create transaction record
        Transaction transaction = new Transaction();
        transaction.setSenderAccount(sourceAccount);
        transaction.setReceiverAccount(targetAccount);
        transaction.setAmount(amount);
        transaction.setTransactionType("TRANSFER");
        transaction.setStatus("SUCCESS");
        transaction.setDescription("Transfer from account " + sourceAccountId + " to account " + targetAccountId);
        transactionRepository.save(transaction);
        
        logger.info("Transfer successful. Source balance: {}, Target balance: {}", 
            sourceAccount.getBalance(), targetAccount.getBalance());
        
        return String.format("Transfer successful. Amount: %.2f transferred from account %d to account %d", 
            amount, sourceAccountId, targetAccountId);
    }
    
    @Override
    public List<Transaction> getAllTransactions() {
        logger.info("Fetching all transactions");
        return transactionRepository.findAllTransactionsOrderByTimeStampDesc();
    }
    
    @Override
    public List<Transaction> getTransactionsBetweenDates(Long accountId, LocalDate startDate, LocalDate endDate) {
        logger.info("Fetching transactions for account {} between {} and {}", 
            accountId, startDate, endDate);
        
        // Verify account exists
        accountRepository.findById(accountId)
            .orElseThrow(() -> new AccountNotFoundException(accountId));
        
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(23, 59, 59);
        
        return transactionRepository.findByAccountNoAndDateRange(accountId, startDateTime, endDateTime);
    }
}
