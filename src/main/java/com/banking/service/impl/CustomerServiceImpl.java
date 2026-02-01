package com.banking.service.impl;

import com.banking.dto.LoginDto;
import com.banking.dto.RegisterDto;
import com.banking.entity.Address;
import com.banking.entity.Customer;
import com.banking.entity.Login;
import com.banking.entity.Account;
import com.banking.exception.CustomerFoundException;
import com.banking.exception.CustomerNotFoundException;
import com.banking.repository.AccountRepository;
import com.banking.repository.CustomerRepository;
import com.banking.service.CustomerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of CustomerService interface
 */
@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {
    
    private static final Logger logger = LoggerFactory.getLogger(CustomerServiceImpl.class);
    
    @Autowired
    private CustomerRepository customerRepository;
    
    @Autowired
    private AccountRepository accountRepository;
    
    @Override
    public Customer register(RegisterDto registerDto) {
        logger.info("Attempting to register customer with email: {}", registerDto.getEmail());
        
        // Check if customer already exists
        if (customerRepository.findByEmail(registerDto.getEmail()).isPresent()) {
            throw new CustomerFoundException("Customer with email " + registerDto.getEmail() + " already exists");
        }
        
        // Create Login entity
        Login login = new Login();
        login.setEmail(registerDto.getEmail());
        login.setPassword(registerDto.getPassword()); // In production, encrypt this
        login.setRole("CUSTOMER");
        
        // Create Customer entity
        Customer customer = new Customer();
        customer.setFullName(registerDto.getFullName());
        customer.setContactNo(registerDto.getContactNo());
        customer.setDateOfBirth(registerDto.getDateOfBirth());
        customer.setLogin(login);
        
        // Add addresses if provided
        if (registerDto.getAddresses() != null && !registerDto.getAddresses().isEmpty()) {
            List<Address> addresses = new ArrayList<>();
            registerDto.getAddresses().forEach(addrDto -> {
                Address address = new Address();
                address.setStreetName(addrDto.getStreetName());
                address.setCity(addrDto.getCity());
                address.setState(addrDto.getState());
                address.setPincode(addrDto.getPincode());
                addresses.add(address);
            });
            customer.setAddresses(addresses);
        }
        
        Customer savedCustomer = customerRepository.save(customer);
        logger.info("Customer registered successfully with ID: {}", savedCustomer.getCustomerId());
        return savedCustomer;
    }
    
    @Override
    public String login(LoginDto loginDto) {
        logger.info("Attempting login for email: {}", loginDto.getEmail());
        
        Customer customer = customerRepository.findByEmail(loginDto.getEmail())
            .orElseThrow(() -> new CustomerNotFoundException("Customer not found with email: " + loginDto.getEmail()));
        
        // In production, use proper password encryption and comparison
        if (!customer.getLogin().getPassword().equals(loginDto.getPassword())) {
            throw new CustomerNotFoundException("Invalid credentials");
        }
        
        logger.info("Login successful for customer ID: {}", customer.getCustomerId());
        return "Login successful for customer: " + customer.getFullName();
    }
    
    @Override
    public Customer addCustomer(Customer customer) {
        logger.info("Adding new customer: {}", customer.getFullName());
        
        if (customer.getLogin() != null && 
            customerRepository.findByEmail(customer.getLogin().getEmail()).isPresent()) {
            throw new CustomerFoundException("Customer with this email already exists");
        }
        
        Customer savedCustomer = customerRepository.save(customer);
        logger.info("Customer added successfully with ID: {}", savedCustomer.getCustomerId());
        return savedCustomer;
    }
    
    @Override
    public List<Customer> getAllCustomers() {
        logger.info("Fetching all customers");
        return customerRepository.findAll();
    }
    
    @Override
    public Customer getCustById(Long custId) {
        logger.info("Fetching customer by ID: {}", custId);
        return customerRepository.findById(custId)
            .orElseThrow(() -> new CustomerNotFoundException(custId));
    }
    
    @Override
    public Customer updateCustomerById(Long custId, Customer customer) {
        logger.info("Updating customer with ID: {}", custId);
        
        Customer existingCustomer = customerRepository.findById(custId)
            .orElseThrow(() -> new CustomerNotFoundException(custId));
        
        if (customer.getFullName() != null) {
            existingCustomer.setFullName(customer.getFullName());
        }
        if (customer.getContactNo() != null) {
            existingCustomer.setContactNo(customer.getContactNo());
        }
        if (customer.getDateOfBirth() != null) {
            existingCustomer.setDateOfBirth(customer.getDateOfBirth());
        }
        if (customer.getAddresses() != null) {
            existingCustomer.setAddresses(customer.getAddresses());
        }
        
        Customer updatedCustomer = customerRepository.save(existingCustomer);
        logger.info("Customer updated successfully with ID: {}", updatedCustomer.getCustomerId());
        return updatedCustomer;
    }
    
    @Override
    public void deleteCustomer(Long custId) {
        logger.info("Deleting customer with ID: {}", custId);
        
        Customer customer = customerRepository.findById(custId)
            .orElseThrow(() -> new CustomerNotFoundException(custId));
        
        customerRepository.delete(customer);
        logger.info("Customer deleted successfully with ID: {}", custId);
    }
    
    @Override
    public Customer updateCustomerName(Long custId, String newName) {
        logger.info("Updating name for customer ID: {}", custId);
        
        Customer customer = customerRepository.findById(custId)
            .orElseThrow(() -> new CustomerNotFoundException(custId));
        
        customer.setFullName(newName);
        return customerRepository.save(customer);
    }
    
    @Override
    public Customer updateCustAddr(Long custId, Address addr) {
        logger.info("Updating address for customer ID: {}", custId);
        
        Customer customer = customerRepository.findById(custId)
            .orElseThrow(() -> new CustomerNotFoundException(custId));
        
        List<Address> addresses = customer.getAddresses();
        if (addresses == null) {
            addresses = new ArrayList<>();
        }
        addresses.add(addr);
        customer.setAddresses(addresses);
        
        return customerRepository.save(customer);
    }
    
    @Override
    public List<Customer> getCustByName(String custName) {
        logger.info("Fetching customers by name: {}", custName);
        return customerRepository.findByNameContaining(custName);
    }
    
    @Override
    public List<Customer> getCustByDob(LocalDate dob) {
        logger.info("Fetching customers by date of birth: {}", dob);
        return customerRepository.findByDateOfBirth(dob);
    }
    
    @Override
    public Customer updateCustDob(Long custId, LocalDate date) {
        logger.info("Updating date of birth for customer ID: {}", custId);
        
        Customer customer = customerRepository.findById(custId)
            .orElseThrow(() -> new CustomerNotFoundException(custId));
        
        customer.setDateOfBirth(date);
        return customerRepository.save(customer);
    }
    
    @Override
    public Customer getCustByEmail(String email) {
        logger.info("Fetching customer by email: {}", email);
        return customerRepository.findByEmail(email)
            .orElseThrow(() -> new CustomerNotFoundException("Customer not found with email: " + email));
    }
    
    @Override
    public Customer getCustomerDetails(Long accountId) {
        logger.info("Fetching customer details for account ID: {}", accountId);
        
        Account account = accountRepository.findById(accountId)
            .orElseThrow(() -> new CustomerNotFoundException("Account not found with ID: " + accountId));
        
        return account.getCustomer();
    }
}
