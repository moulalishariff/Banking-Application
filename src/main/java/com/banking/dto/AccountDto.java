package com.banking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for account creation
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountDto {
    
    @NotBlank(message = "Account type is required")
    @Pattern(regexp = "SAVING|CURRENT", message = "Account type must be SAVING or CURRENT")
    private String accountType;
    
    @NotNull(message = "Initial deposit is required")
    private Double initialDeposit;
    
    @NotNull(message = "Customer ID is required")
    private Long customerId;
}
