package com.cure.global.consultant.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QueryResponse {
    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private String query;
    private QueryRequest.ContactMethod preferredContactMethod;
    private LocalDateTime createdAt;
    private String status;
}
