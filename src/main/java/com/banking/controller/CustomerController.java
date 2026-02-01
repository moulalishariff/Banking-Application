package com.banking.controller;

import com.banking.dto.AddressDto;
import com.banking.entity.Address;
import com.banking.entity.Customer;
import com.banking.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * REST Controller for customer operations
 */
@RestController
@RequestMapping("/customers")
@CrossOrigin(origins = "*")
public class CustomerController {
    
    @Autowired
    private CustomerService customerService;
    
    /**
     * Get all customers
     * GET /api/customers
     */
    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        List<Customer> customers = customerService.getAllCustomers();
        return new ResponseEntity<>(customers, HttpStatus.OK);
    }
    
    /**
     * Create a new customer
     * POST /api/customers
     */
    @PostMapping
    public ResponseEntity<Customer> createCustomer(@Valid @RequestBody Customer customer) {
        Customer createdCustomer = customerService.addCustomer(customer);
        return new ResponseEntity<>(createdCustomer, HttpStatus.CREATED);
    }
    
    /**
     * Delete customer by ID
     * DELETE /api/customers/{cust_id}
     */
    @DeleteMapping("/{cust_id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable("cust_id") Long custId) {
        customerService.deleteCustomer(custId);
        return new ResponseEntity<>("Customer deleted successfully", HttpStatus.OK);
    }
    
    /**
     * Update customer details
     * PUT /api/customers
     */
    @PutMapping
    public ResponseEntity<Customer> updateCustomer(@RequestParam Long custId, 
                                                   @Valid @RequestBody Customer customer) {
        Customer updatedCustomer = customerService.updateCustomerById(custId, customer);
        return new ResponseEntity<>(updatedCustomer, HttpStatus.OK);
    }
    
    /**
     * Update customer contact number
     * PATCH /api/customers/{cust_id}
     */
    @PatchMapping("/{cust_id}")
    public ResponseEntity<Customer> updateCustomerContact(@PathVariable("cust_id") Long custId,
                                                          @RequestParam String contactNo) {
        Customer customer = customerService.getCustById(custId);
        customer.setContactNo(contactNo);
        Customer updatedCustomer = customerService.updateCustomerById(custId, customer);
        return new ResponseEntity<>(updatedCustomer, HttpStatus.OK);
    }
    
    /**
     * Get customer by ID
     * GET /api/customers/{cust_id}
     */
    @GetMapping("/{cust_id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable("cust_id") Long custId) {
        Customer customer = customerService.getCustById(custId);
        return new ResponseEntity<>(customer, HttpStatus.OK);
    }
    
    /**
     * Get customers by name
     * GET /api/customers/search/name
     */
    @GetMapping("/search/name")
    public ResponseEntity<List<Customer>> getCustomersByName(@RequestParam String name) {
        List<Customer> customers = customerService.getCustByName(name);
        return new ResponseEntity<>(customers, HttpStatus.OK);
    }
    
    /**
     * Get customers by date of birth
     * GET /api/customers/search/dob
     */
    @GetMapping("/search/dob")
    public ResponseEntity<List<Customer>> getCustomersByDob(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dob) {
        List<Customer> customers = customerService.getCustByDob(dob);
        return new ResponseEntity<>(customers, HttpStatus.OK);
    }
    
    /**
     * Update customer date of birth
     * PATCH /api/customers/{cust_id}/dob
     */
    @PatchMapping("/{cust_id}/dob")
    public ResponseEntity<Customer> updateCustomerDob(@PathVariable("cust_id") Long custId,
                                                      @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dob) {
        Customer customer = customerService.updateCustDob(custId, dob);
        return new ResponseEntity<>(customer, HttpStatus.OK);
    }
    
    /**
     * Update customer name
     * PATCH /api/customers/{cust_id}/name
     */
    @PatchMapping("/{cust_id}/name")
    public ResponseEntity<Customer> updateCustomerName(@PathVariable("cust_id") Long custId,
                                                       @RequestParam String name) {
        Customer customer = customerService.updateCustomerName(custId, name);
        return new ResponseEntity<>(customer, HttpStatus.OK);
    }
    
    /**
     * Update customer address
     * PATCH /api/customers/{cust_id}/address
     */
    @PatchMapping("/{cust_id}/address")
    public ResponseEntity<Customer> updateCustomerAddress(@PathVariable("cust_id") Long custId,
                                                          @Valid @RequestBody AddressDto addressDto) {
        Address address = new Address();
        address.setStreetName(addressDto.getStreetName());
        address.setCity(addressDto.getCity());
        address.setState(addressDto.getState());
        address.setPincode(addressDto.getPincode());
        
        Customer customer = customerService.updateCustAddr(custId, address);
        return new ResponseEntity<>(customer, HttpStatus.OK);
    }
    
    /**
     * Get customer by email
     * GET /api/customers/search/email
     */
    @GetMapping("/search/email")
    public ResponseEntity<Customer> getCustomerByEmail(@RequestParam String email) {
        Customer customer = customerService.getCustByEmail(email);
        return new ResponseEntity<>(customer, HttpStatus.OK);
    }
}
