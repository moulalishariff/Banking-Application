package com.banking.service.impl;

import com.banking.entity.Account;
import com.banking.entity.Customer;
import com.banking.entity.Transaction;
import com.banking.exception.AccountNotFoundException;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidTransactionException;
import com.banking.repository.AccountRepository;
import com.banking.repository.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for TransactionServiceImpl
 */
@ExtendWith(MockitoExtension.class)
class TransactionServiceImplTest {
    
    @Mock
    private TransactionRepository transactionRepository;
    
    @Mock
    private AccountRepository accountRepository;
    
    @InjectMocks
    private TransactionServiceImpl transactionService;
    
    private Account testAccount;
    private Customer testCustomer;
    
    @BeforeEach
    void setUp() {
        testCustomer = new Customer();
        testCustomer.setCustomerId(1L);
        testCustomer.setFullName("Test Customer");
        testCustomer.setContactNo("1234567890");
        
        testAccount = new Account();
        testAccount.setAccountNo(1L);
        testAccount.setAccountType("SAVING");
        testAccount.setBalance(5000.0);
        testAccount.setCustomer(testCustomer);
        testAccount.setFrozen(false);
    }
    
    @Test
    void testDepositSuccess() {
        // Arrange
        when(accountRepository.findById(1L)).thenReturn(Optional.of(testAccount));
        when(accountRepository.save(any(Account.class))).thenReturn(testAccount);
        when(transactionRepository.save(any(Transaction.class))).thenReturn(new Transaction());
        
        // Act
        String result = transactionService.deposit(1000.0, 1L);
        
        // Assert
        assertTrue(result.contains("successful"));
        assertEquals(6000.0, testAccount.getBalance());
        verify(accountRepository, times(1)).save(any(Account.class));
        verify(transactionRepository, times(1)).save(any(Transaction.class));
    }
    
    @Test
    void testDepositNegativeAmount() {
        // Act & Assert
        assertThrows(InvalidTransactionException.class, () -> {
            transactionService.deposit(-100.0, 1L);
        });
    }
    
    @Test
    void testDepositAccountNotFound() {
        // Arrange
        when(accountRepository.findById(999L)).thenReturn(Optional.empty());
        
        // Act & Assert
        assertThrows(AccountNotFoundException.class, () -> {
            transactionService.deposit(1000.0, 999L);
        });
    }
    
    @Test
    void testDepositToFrozenAccount() {
        // Arrange
        testAccount.setFrozen(true);
        when(accountRepository.findById(1L)).thenReturn(Optional.of(testAccount));
        
        // Act & Assert
        assertThrows(InvalidTransactionException.class, () -> {
            transactionService.deposit(1000.0, 1L);
        });
    }
    
    @Test
    void testWithdrawSuccess() {
        // Arrange
        when(accountRepository.findById(1L)).thenReturn(Optional.of(testAccount));
        when(accountRepository.save(any(Account.class))).thenReturn(testAccount);
        when(transactionRepository.save(any(Transaction.class))).thenReturn(new Transaction());
        
        // Act
        String result = transactionService.withdraw(1000.0, 1L);
        
        // Assert
        assertTrue(result.contains("successful"));
        assertEquals(4000.0, testAccount.getBalance());
        verify(accountRepository, times(1)).save(any(Account.class));
        verify(transactionRepository, times(1)).save(any(Transaction.class));
    }
    
    @Test
    void testWithdrawInsufficientBalance() {
        // Arrange
        when(accountRepository.findById(1L)).thenReturn(Optional.of(testAccount));
        
        // Act & Assert
        assertThrows(InsufficientBalanceException.class, () -> {
            transactionService.withdraw(10000.0, 1L);
        });
    }
    
    @Test
    void testTransferSuccess() {
        // Arrange
        Account targetAccount = new Account();
        targetAccount.setAccountNo(2L);
        targetAccount.setAccountType("CURRENT");
        targetAccount.setBalance(3000.0);
        targetAccount.setCustomer(testCustomer);
        targetAccount.setFrozen(false);
        
        when(accountRepository.findById(1L)).thenReturn(Optional.of(testAccount));
        when(accountRepository.findById(2L)).thenReturn(Optional.of(targetAccount));
        when(accountRepository.save(any(Account.class))).thenReturn(testAccount);
        when(transactionRepository.save(any(Transaction.class))).thenReturn(new Transaction());
        
        // Act
        String result = transactionService.transferAmount(1L, 2L, 1000.0);
        
        // Assert
        assertTrue(result.contains("successful"));
        assertEquals(4000.0, testAccount.getBalance());
        assertEquals(4000.0, targetAccount.getBalance());
        verify(accountRepository, times(2)).save(any(Account.class));
        verify(transactionRepository, times(1)).save(any(Transaction.class));
    }
    
    @Test
    void testTransferToSameAccount() {
        // Act & Assert
        assertThrows(InvalidTransactionException.class, () -> {
            transactionService.transferAmount(1L, 1L, 1000.0);
        });
    }
    
    @Test
    void testTransferInsufficientBalance() {
        // Arrange
        Account targetAccount = new Account();
        targetAccount.setAccountNo(2L);
        targetAccount.setAccountType("CURRENT");
        targetAccount.setBalance(3000.0);
        targetAccount.setCustomer(testCustomer);
        targetAccount.setFrozen(false);
        
        when(accountRepository.findById(1L)).thenReturn(Optional.of(testAccount));
        when(accountRepository.findById(2L)).thenReturn(Optional.of(targetAccount));
        
        // Act & Assert
        assertThrows(InsufficientBalanceException.class, () -> {
            transactionService.transferAmount(1L, 2L, 10000.0);
        });
    }
}
