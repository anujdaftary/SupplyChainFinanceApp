package com.example.springboot.repository;

import com.example.springboot.entity.Invoice;
import com.example.springboot.entity.InvoiceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {

    List<Invoice> findBySupplierId(Long supplierId);

    List<Invoice> findByBuyerId(Long buyerId);

    List<Invoice> findByStatus(InvoiceStatus status);

    boolean existsByInvoiceNumber(String invoiceNumber);
}
