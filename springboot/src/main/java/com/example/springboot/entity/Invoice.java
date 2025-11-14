package com.example.springboot.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="invoices")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true)
    private String invoiceNumber;

    @ManyToOne(optional=false, fetch=FetchType.LAZY)
    @JoinColumn(name="supplier_id")
    private User supplier;

    @ManyToOne(optional=false, fetch=FetchType.LAZY)
    @JoinColumn(name="buyer_id")
    private User buyer;

    @Column(nullable=false, precision=19, scale=2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private InvoiceStatus status;

    private LocalDateTime dueDate;

    private String description;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = createdAt;
        if (status == null) status = InvoiceStatus.CREATED;
    }

    @PreUpdate
    void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
