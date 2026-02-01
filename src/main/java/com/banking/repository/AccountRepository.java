package com.banking.repository;

import com.banking.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Account entity operations
 */
@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    
    /**
     * Find all accounts by customer ID
     */
    @Query("SELECT a FROM Account a WHERE a.customer.customerId = :customerId")
    List<Account> findByCustomerId(@Param("customerId") Long customerId);
    
    /**
     * Find account by account number
     */
    Optional<Account> findByAccountNo(Long accountNo);
    
    /**
     * Check if account exists by account number
     */
    boolean existsByAccountNo(Long accountNo);
    
    /**
     * Find all accounts by account type
     */
    List<Account> findByAccountType(String accountType);
    
    /**
     * Find frozen accounts
     */
    List<Account> findByIsFrozen(boolean isFrozen);
}
