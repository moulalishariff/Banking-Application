package com.banking.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Transaction entity representing banking transactions
 */
@Entity
@Table(name = "transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sender_account_no")
    @JsonBackReference("sender-account")
    private Account senderAccount;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "receiver_account_no")
    @JsonBackReference("receiver-account")
    private Account receiverAccount;
    
    @NotNull(message = "Amount is required")
    @Column(nullable = false)
    private Double amount;
    
    @NotBlank(message = "Transaction type is required")
    @Column(nullable = false)
    private String transactionType; // DEPOSIT, WITHDRAW, TRANSFER
    
    @Column(nullable = false)
    private LocalDateTime timeStamp;
    
    @Column(nullable = false)
    private String status; // SUCCESS, FAILED, PENDING
    
    @Column
    private String description;
    
    @PrePersist
    protected void onCreate() {
        timeStamp = LocalDateTime.now();
    }
}
