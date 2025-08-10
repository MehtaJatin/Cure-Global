package com.cure.global.consultant.dto;

import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Data
public class QueryRequest {
    @NotBlank(message = "Name is required")
    private String name;
    
    @NotBlank(message = "Email is required")
    private String email;
    
    @NotBlank(message = "Phone number is required")
    private String phoneNumber;
    
    @NotBlank(message = "Query cannot be empty")
    private String query;
    
    @NotNull(message = "Preferred contact method is required")
    private ContactMethod preferredContactMethod;
    
    public enum ContactMethod {
        EMAIL, WHATSAPP, PHONE
    }
}
