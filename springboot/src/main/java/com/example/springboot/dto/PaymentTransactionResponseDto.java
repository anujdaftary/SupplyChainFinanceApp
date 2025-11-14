package com.example.springboot.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentTransactionResponseDto {

    private Long id;
    private Long financingRequestId;
    private BigDecimal amount;
    private String type;   // DISBURSEMENT, REPAYMENT
    private String status; // INITIATED, SUCCESS, FAILED
    private LocalDateTime timestamp;
}
