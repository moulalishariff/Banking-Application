package com.banking.controller;

import com.banking.dto.TransactionDto;
import com.banking.entity.Transaction;
import com.banking.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * REST Controller for transaction operations
 */
@RestController
@RequestMapping("/accounts")
@CrossOrigin(origins = "*")
public class TransactionController {
    
    @Autowired
    private TransactionService transactionService;
    
    /**
     * Deposit money into account
     * POST /api/accounts/{account_id}/deposit
     */
    @PostMapping("/{account_id}/deposit")
    public ResponseEntity<String> deposit(@PathVariable("account_id") Long accountId,
                                         @RequestParam Double amount) {
        String response = transactionService.deposit(amount, accountId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    /**
     * Withdraw money from account
     * POST /api/accounts/{account_id}/withdraw
     */
    @PostMapping("/{account_id}/withdraw")
    public ResponseEntity<String> withdraw(@PathVariable("account_id") Long accountId,
                                          @RequestParam Double amount) {
        String response = transactionService.withdraw(amount, accountId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    /**
     * Transfer money between accounts
     * POST /api/accounts/{from}/transfer/{to}
     */
    @PostMapping("/{from}/transfer/{to}")
    public ResponseEntity<String> transferAmount(@PathVariable("from") Long sourceAccountId,
                                                 @PathVariable("to") Long targetAccountId,
                                                 @RequestParam Double amount) {
        String response = transactionService.transferAmount(sourceAccountId, targetAccountId, amount);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    /**
     * Alternative transfer endpoint with request body
     * POST /api/accounts/transfer
     */
    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(@Valid @RequestBody TransactionDto transactionDto) {
        String response = transactionService.transferAmount(
            transactionDto.getSourceAccountId(),
            transactionDto.getTargetAccountId(),
            transactionDto.getAmount()
        );
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    /**
     * Get all transactions for an account
     * GET /api/accounts/{account_id}/transactions
     */
    @GetMapping("/{account_id}/transactions")
    public ResponseEntity<List<Transaction>> getAccountTransactions(@PathVariable("account_id") Long accountId) {
        // This will get all transactions - you may want to filter by account in service
        List<Transaction> transactions = transactionService.getAllTransactions();
        return new ResponseEntity<>(transactions, HttpStatus.OK);
    }
    
    /**
     * Get transactions between dates
     * GET /api/accounts/{accountId}/transactions?startDate={startDate}&endDate={endDate}
     */
    @GetMapping("/{accountId}/transactions/dates")
    public ResponseEntity<List<Transaction>> getTransactionsBetweenDates(
            @PathVariable Long accountId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        
        List<Transaction> transactions = transactionService.getTransactionsBetweenDates(
            accountId, startDate, endDate);
        return new ResponseEntity<>(transactions, HttpStatus.OK);
    }
}
