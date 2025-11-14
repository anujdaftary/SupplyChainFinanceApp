package com.example.springboot.dto;

import com.example.springboot.entity.InvoiceStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceResponse {

    private Long id;
    private String invoiceNumber;
    private Long supplierId;
    private Long buyerId;
    private BigDecimal amount;
    private InvoiceStatus status;
    private LocalDateTime dueDate;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
