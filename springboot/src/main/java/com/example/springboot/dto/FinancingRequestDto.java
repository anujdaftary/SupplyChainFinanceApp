package com.example.springboot.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class FinancingRequestDto {

    private Long invoiceId;
    private Long financierId; // optional on request; can be assigned later
    private BigDecimal requestedAmount;
}
