package com.banking.repository;

import com.banking.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository interface for Transaction entity operations
 */
@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    
    /**
     * Find all transactions for a specific account (sent or received)
     */
    @Query("SELECT t FROM Transaction t WHERE t.senderAccount.accountNo = :accountNo OR t.receiverAccount.accountNo = :accountNo ORDER BY t.timeStamp DESC")
    List<Transaction> findByAccountNo(@Param("accountNo") Long accountNo);
    
    /**
     * Find transactions between two dates for a specific account
     */
    @Query("SELECT t FROM Transaction t WHERE (t.senderAccount.accountNo = :accountNo OR t.receiverAccount.accountNo = :accountNo) " +
           "AND t.timeStamp BETWEEN :startDate AND :endDate ORDER BY t.timeStamp DESC")
    List<Transaction> findByAccountNoAndDateRange(
        @Param("accountNo") Long accountNo,
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );
    
    /**
     * Find all transactions
     */
    @Query("SELECT t FROM Transaction t ORDER BY t.timeStamp DESC")
    List<Transaction> findAllTransactionsOrderByTimeStampDesc();
    
    /**
     * Find transactions by type
     */
    List<Transaction> findByTransactionType(String transactionType);
    
    /**
     * Find transactions by status
     */
    List<Transaction> findByStatus(String status);
}
