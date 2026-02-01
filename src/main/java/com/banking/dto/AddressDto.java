package com.banking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for address
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddressDto {
    
    @NotBlank(message = "Street name is required")
    private String streetName;
    
    @NotBlank(message = "City is required")
    private String city;
    
    @NotBlank(message = "State is required")
    private String state;
    
    @NotNull(message = "Pincode is required")
    private Integer pincode;
}
