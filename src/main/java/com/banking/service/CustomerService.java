package com.banking.service;

import com.banking.dto.LoginDto;
import com.banking.dto.RegisterDto;
import com.banking.entity.Address;
import com.banking.entity.Customer;

import java.time.LocalDate;
import java.util.List;

/**
 * Service interface for Customer operations
 */
public interface CustomerService {
    
    /**
     * Register a new customer
     */
    Customer register(RegisterDto registerDto);
    
    /**
     * Login a customer
     */
    String login(LoginDto loginDto);
    
    /**
     * Add a new customer
     */
    Customer addCustomer(Customer customer);
    
    /**
     * Get all customers
     */
    List<Customer> getAllCustomers();
    
    /**
     * Get customer by ID
     */
    Customer getCustById(Long custId);
    
    /**
     * Update customer by ID
     */
    Customer updateCustomerById(Long custId, Customer customer);
    
    /**
     * Delete customer by ID
     */
    void deleteCustomer(Long custId);
    
    /**
     * Update customer name
     */
    Customer updateCustomerName(Long custId, String newName);
    
    /**
     * Update customer address
     */
    Customer updateCustAddr(Long custId, Address addr);
    
    /**
     * Get customers by name
     */
    List<Customer> getCustByName(String custName);
    
    /**
     * Get customers by date of birth
     */
    List<Customer> getCustByDob(LocalDate dob);
    
    /**
     * Update customer date of birth
     */
    Customer updateCustDob(Long custId, LocalDate date);
    
    /**
     * Get customer by email
     */
    Customer getCustByEmail(String email);
    
    /**
     * Get customer details by account ID
     */
    Customer getCustomerDetails(Long accountId);
}
