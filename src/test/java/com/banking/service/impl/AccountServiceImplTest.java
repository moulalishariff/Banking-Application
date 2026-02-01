package com.banking.service.impl;

import com.banking.entity.Account;
import com.banking.entity.Customer;
import com.banking.exception.AccountNotFoundException;
import com.banking.exception.CustomerNotFoundException;
import com.banking.exception.InvalidTransactionException;
import com.banking.repository.AccountRepository;
import com.banking.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for AccountServiceImpl
 */
@ExtendWith(MockitoExtension.class)
class AccountServiceImplTest {
    
    @Mock
    private AccountRepository accountRepository;
    
    @Mock
    private CustomerRepository customerRepository;
    
    @InjectMocks
    private AccountServiceImpl accountService;
    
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
    }
    
    @Test
    void testAddAccountSuccess() {
        // Arrange
        when(customerRepository.findById(1L)).thenReturn(Optional.of(testCustomer));
        when(accountRepository.save(any(Account.class))).thenReturn(testAccount);
        
        // Act
        Account result = accountService.addAccount(testAccount);
        
        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getAccountNo());
        assertEquals("SAVING", result.getAccountType());
        verify(accountRepository, times(1)).save(any(Account.class));
    }
    
    @Test
    void testAddAccountCustomerNotFound() {
        // Arrange
        when(customerRepository.findById(999L)).thenReturn(Optional.empty());
        testAccount.getCustomer().setCustomerId(999L);
        
        // Act & Assert
        assertThrows(CustomerNotFoundException.class, () -> {
            accountService.addAccount(testAccount);
        });
    }
    
    @Test
    void testGetAccountDetailByIdSuccess() {
        // Arrange
        when(accountRepository.findById(1L)).thenReturn(Optional.of(testAccount));
        
        // Act
        Account result = accountService.getAccountDetailById(1L);
        
        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getAccountNo());
        assertEquals(5000.0, result.getBalance());
    }
    
    @Test
    void testGetAccountDetailByIdNotFound() {
        // Arrange
        when(accountRepository.findById(999L)).thenReturn(Optional.empty());
        
        // Act & Assert
        assertThrows(AccountNotFoundException.class, () -> {
            accountService.getAccountDetailById(999L);
        });
    }
    
    @Test
    void testGetAllAccounts() {
        // Arrange
        List<Account> accounts = Arrays.asList(testAccount);
        when(accountRepository.findAll()).thenReturn(accounts);
        
        // Act
        List<Account> result = accountService.getAllAccounts();
        
        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(accountRepository, times(1)).findAll();
    }
    
    @Test
    void testGetAccountsByCustIdSuccess() {
        // Arrange
        when(customerRepository.findById(1L)).thenReturn(Optional.of(testCustomer));
        when(accountRepository.findByCustomerId(1L)).thenReturn(Arrays.asList(testAccount));
        
        // Act
        List<Account> result = accountService.getAccountsByCustId(1L);
        
        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(1L, result.get(0).getAccountNo());
    }
    
    @Test
    void testUpdateAccountSuccess() {
        // Arrange
        when(accountRepository.findById(1L)).thenReturn(Optional.of(testAccount));
        when(accountRepository.save(any(Account.class))).thenReturn(testAccount);
        
        Account updatedAccount = new Account();
        updatedAccount.setAccountNo(1L);
        updatedAccount.setAccountType("CURRENT");
        updatedAccount.setBalance(7000.0);
        
        // Act
        Account result = accountService.updateAccount(updatedAccount);
        
        // Assert
        assertNotNull(result);
        assertEquals("CURRENT", result.getAccountType());
        verify(accountRepository, times(1)).save(any(Account.class));
    }
    
    @Test
    void testDeleteAccountSuccess() {
        // Arrange
        testAccount.setBalance(0.0);
        when(accountRepository.findById(1L)).thenReturn(Optional.of(testAccount));
        doNothing().when(accountRepository).delete(any(Account.class));
        
        // Act
        accountService.deleteAccount(1L);
        
        // Assert
        verify(accountRepository, times(1)).delete(any(Account.class));
    }
    
    @Test
    void testDeleteAccountWithBalance() {
        // Arrange
        when(accountRepository.findById(1L)).thenReturn(Optional.of(testAccount));
        
        // Act & Assert
        assertThrows(InvalidTransactionException.class, () -> {
            accountService.deleteAccount(1L);
        });
    }
    
    @Test
    void testGetAccountBalance() {
        // Arrange
        when(accountRepository.findById(1L)).thenReturn(Optional.of(testAccount));
        
        // Act
        Double balance = accountService.getAccountBalance(1L);
        
        // Assert
        assertEquals(5000.0, balance);
    }
    
    @Test
    void testVerifyAccountExists() {
        // Arrange
        when(accountRepository.existsByAccountNo(1L)).thenReturn(true);
        
        // Act
        boolean exists = accountService.verifyAccountExists(1L);
        
        // Assert
        assertTrue(exists);
    }
    
    @Test
    void testFreezeAccount() {
        // Arrange
        when(accountRepository.findById(1L)).thenReturn(Optional.of(testAccount));
        when(accountRepository.save(any(Account.class))).thenReturn(testAccount);
        
        // Act
        String result = accountService.freezeAccount(1L);
        
        // Assert
        assertTrue(result.contains("frozen successfully"));
        assertTrue(testAccount.isFrozen());
    }
    
    @Test
    void testUnfreezeAccount() {
        // Arrange
        testAccount.setFrozen(true);
        when(accountRepository.findById(1L)).thenReturn(Optional.of(testAccount));
        when(accountRepository.save(any(Account.class))).thenReturn(testAccount);
        
        // Act
        String result = accountService.unfreezeAccount(1L);
        
        // Assert
        assertTrue(result.contains("unfrozen successfully"));
        assertFalse(testAccount.isFrozen());
    }
}
