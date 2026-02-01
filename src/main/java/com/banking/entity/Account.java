package com.banking.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Account entity representing bank accounts
 */
@Entity
@Table(name = "accounts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Account {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accountNo;
    
    @NotBlank(message = "Account type is required")
    @Column(nullable = false)
    private String accountType; // SAVING or CURRENT
    
    @NotNull(message = "Balance is required")
    @Column(nullable = false)
    private Double balance = 0.0;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    @JsonBackReference
    private Customer customer;
    
    @OneToMany(mappedBy = "senderAccount", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference("sender-account")
    private List<Transaction> sentTransactions = new ArrayList<>();
    
    @OneToMany(mappedBy = "receiverAccount", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference("receiver-account")
    private List<Transaction> receivedTransactions = new ArrayList<>();
    
    @Column
    private LocalDate createdAt;
    
    @Column
    private boolean isFrozen = false;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDate.now();
    }
}
