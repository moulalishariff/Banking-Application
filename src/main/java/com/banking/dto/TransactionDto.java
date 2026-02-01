package com.banking.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for transaction requests
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionDto {
    
    @NotNull(message = "Source account number is required")
    private Long sourceAccountId;
    
    @NotNull(message = "Target account number is required")
    private Long targetAccountId;
    
    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be positive")
    private Double amount;
    
    private String description;
}
