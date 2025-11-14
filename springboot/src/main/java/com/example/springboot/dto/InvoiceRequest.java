package com.example.springboot.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class InvoiceRequest {

    private Long supplierId;
    private Long buyerId;
    private BigDecimal amount;
    private LocalDateTime dueDate;
    private String description;
}
