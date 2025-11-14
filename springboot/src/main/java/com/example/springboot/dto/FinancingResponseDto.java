package com.example.springboot.dto;

import com.example.springboot.entity.FinancingStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FinancingResponseDto {

    private Long id;
    private Long invoiceId;
    private Long financierId;
    private BigDecimal requestedAmount;
    private BigDecimal approvedAmount;
    private FinancingStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
