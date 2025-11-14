package com.example.springboot.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="financing_requests")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FinancingRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false, fetch=FetchType.LAZY)
    @JoinColumn(name="invoice_id")
    private Invoice invoice;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="financier_id")
    private User financier;

    @Column(nullable=false, precision=19, scale=2)
    private BigDecimal requestedAmount;

    @Column(precision=19, scale=2)
    private BigDecimal approvedAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private FinancingStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = createdAt;
        if (status == null) status = FinancingStatus.REQUESTED;
    }
    @PreUpdate
    void preUpdate() { updatedAt = LocalDateTime.now(); }
}
