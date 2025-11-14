package com.example.springboot.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="payment_transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentTransaction {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false, fetch=FetchType.LAZY)
    @JoinColumn(name="financing_request_id")
    private FinancingRequest financingRequest;

    @Column(nullable=false, precision=19, scale=2)
    private BigDecimal amount;

    @Column(nullable=false)
    private String type;   // DISBURSEMENT, REPAYMENT

    @Column(nullable=false)
    private String status; // INITIATED, SUCCESS, FAILED

    private LocalDateTime timestamp;

    @PrePersist
    void prePersist() {
        if (timestamp == null) timestamp = LocalDateTime.now();
    }
}
