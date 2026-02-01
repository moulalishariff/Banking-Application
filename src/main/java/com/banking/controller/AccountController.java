package com.banking.controller;

import com.banking.dto.AccountDto;
import com.banking.entity.Account;
import com.banking.entity.Customer;
import com.banking.service.AccountService;
import com.banking.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for account operations
 */
@RestController
@RequestMapping("/accounts")
@CrossOrigin(origins = "*")
public class AccountController {
    
    @Autowired
    private AccountService accountService;
    
    @Autowired
    private CustomerService customerService;
    
    /**
     * Create a new bank account
     * POST /api/accounts
     */
    @PostMapping
    public ResponseEntity<Account> createAccount(@Valid @RequestBody AccountDto accountDto) {
        Customer customer = customerService.getCustById(accountDto.getCustomerId());
        
        Account account = new Account();
        account.setAccountType(accountDto.getAccountType());
        account.setBalance(accountDto.getInitialDeposit());
        account.setCustomer(customer);
        
        Account createdAccount = accountService.addAccount(account);
        return new ResponseEntity<>(createdAccount, HttpStatus.CREATED);
    }
    
    /**
     * Get account details by account ID
     * GET /api/accounts/{account_id}
     */
    @GetMapping("/{account_id}")
    public ResponseEntity<Account> getAccountById(@PathVariable("account_id") Long accountId) {
        Account account = accountService.getAccountDetailById(accountId);
        return new ResponseEntity<>(account, HttpStatus.OK);
    }
    
    /**
     * Get all accounts
     * GET /api/accounts
     */
    @GetMapping
    public ResponseEntity<List<Account>> getAllAccounts() {
        List<Account> accounts = accountService.getAllAccounts();
        return new ResponseEntity<>(accounts, HttpStatus.OK);
    }
    
    /**
     * Get all accounts by customer ID
     * GET /api/accounts/customer/{custId}
     */
    @GetMapping("/customer/{custId}")
    public ResponseEntity<List<Account>> getAccountsByCustomerId(@PathVariable Long custId) {
        List<Account> accounts = accountService.getAccountsByCustId(custId);
        return new ResponseEntity<>(accounts, HttpStatus.OK);
    }
    
    /**
     * Update account details
     * PUT /api/accounts
     */
    @PutMapping
    public ResponseEntity<Account> updateAccount(@Valid @RequestBody Account account) {
        Account updatedAccount = accountService.updateAccount(account);
        return new ResponseEntity<>(updatedAccount, HttpStatus.OK);
    }
    
    /**
     * Delete account by account ID
     * DELETE /api/accounts/{account_id}
     */
    @DeleteMapping("/{account_id}")
    public ResponseEntity<String> deleteAccount(@PathVariable("account_id") Long accountId) {
        accountService.deleteAccount(accountId);
        return new ResponseEntity<>("Account deleted successfully", HttpStatus.OK);
    }
    
    /**
     * Get account balance
     * GET /api/accounts/{account_id}/balance
     */
    @GetMapping("/{account_id}/balance")
    public ResponseEntity<Double> getAccountBalance(@PathVariable("account_id") Long accountId) {
        Double balance = accountService.getAccountBalance(accountId);
        return new ResponseEntity<>(balance, HttpStatus.OK);
    }
    
    /**
     * Check if account exists
     * GET /api/accounts/exists/{account_id}
     */
    @GetMapping("/exists/{account_id}")
    public ResponseEntity<Boolean> verifyAccountExists(@PathVariable("account_id") Long accountId) {
        boolean exists = accountService.verifyAccountExists(accountId);
        return new ResponseEntity<>(exists, HttpStatus.OK);
    }
    
    /**
     * Freeze account
     * POST /api/accounts/{account_id}/freeze
     */
    @PostMapping("/{account_id}/freeze")
    public ResponseEntity<String> freezeAccount(@PathVariable("account_id") Long accountId) {
        String response = accountService.freezeAccount(accountId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    /**
     * Unfreeze account
     * POST /api/accounts/{account_id}/unfreeze
     */
    @PostMapping("/{account_id}/unfreeze")
    public ResponseEntity<String> unfreezeAccount(@PathVariable("account_id") Long accountId) {
        String response = accountService.unfreezeAccount(accountId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    /**
     * Get account holder details
     * GET /api/accounts/{account_id}/holder
     */
    @GetMapping("/{account_id}/holder")
    public ResponseEntity<Customer> getAccountHolderDetails(@PathVariable("account_id") Long accountId) {
        Customer customer = customerService.getCustomerDetails(accountId);
        return new ResponseEntity<>(customer, HttpStatus.OK);
    }
    
    /**
     * Get account statement between dates
     * GET /api/accounts/{account_id}/statement
     */
    @GetMapping("/{account_id}/statement")
    public ResponseEntity<String> getAccountStatement(@PathVariable("account_id") Long accountId,
                                                      @RequestParam String startDate,
                                                      @RequestParam String endDate) {
        // This would typically call a method to generate statement
        // For now, returning a placeholder
        return new ResponseEntity<>("Account statement feature - to be implemented", HttpStatus.OK);
    }
}
