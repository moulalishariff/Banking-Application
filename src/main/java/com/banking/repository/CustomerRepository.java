package com.banking.repository;

import com.banking.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Customer entity operations
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    
    /**
     * Find customer by email
     */
    @Query("SELECT c FROM Customer c WHERE c.login.email = :email")
    Optional<Customer> findByEmail(@Param("email") String email);
    
    /**
     * Find customers by name (case-insensitive partial match)
     */
    @Query("SELECT c FROM Customer c WHERE LOWER(c.fullName) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Customer> findByNameContaining(@Param("name") String name);
    
    /**
     * Find customers by date of birth
     */
    List<Customer> findByDateOfBirth(LocalDate dob);
    
    /**
     * Find customers by contact number
     */
    Optional<Customer> findByContactNo(String contactNo);
}
