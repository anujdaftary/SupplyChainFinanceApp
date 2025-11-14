package com.example.springboot.service;

import com.example.springboot.dto.InvoiceRequest;
import com.example.springboot.dto.InvoiceResponse;
import com.example.springboot.entity.Invoice;
import com.example.springboot.entity.InvoiceStatus;
import com.example.springboot.entity.Role;
import com.example.springboot.entity.User;
import com.example.springboot.exception.BadRequestException;
import com.example.springboot.exception.NotFoundException;
import com.example.springboot.repository.InvoiceRepository;
import com.example.springboot.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class InvoiceService {

    private final InvoiceRepository invoiceRepo;
    private final UserRepository userRepo;
    private final AuditLogService audit;

    public InvoiceService(InvoiceRepository invoiceRepo, UserRepository userRepo, AuditLogService audit) {
        this.invoiceRepo = invoiceRepo;
        this.userRepo = userRepo;
        this.audit = audit;
    }

    @Transactional
    public InvoiceResponse create(InvoiceRequest req, String performedBy) {
        User supplier = userRepo.findById(req.getSupplierId())
                .orElseThrow(() -> new NotFoundException("Supplier not found"));
        User buyer = userRepo.findById(req.getBuyerId())
                .orElseThrow(() -> new NotFoundException("Buyer not found"));

        if (supplier.getRole() != Role.SUPPLIER) throw new BadRequestException("supplierId is not SUPPLIER");
        if (buyer.getRole() != Role.BUYER) throw new BadRequestException("buyerId is not BUYER");

        String invNo = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        while (invoiceRepo.existsByInvoiceNumber(invNo)) { invNo = UUID.randomUUID().toString().substring(0, 8).toUpperCase(); }

        Invoice invoice = Invoice.builder()
                .invoiceNumber(invNo)
                .supplier(supplier)
                .buyer(buyer)
                .amount(req.getAmount())
                .dueDate(req.getDueDate())
                .description(req.getDescription())
                .status(InvoiceStatus.CREATED)
                .build();

        invoiceRepo.save(invoice);
        audit.log("Invoice", invoice.getId(), "CREATE", performedBy, "Created " + invNo);

        return toResponse(invoice);
    }

    public List<InvoiceResponse> listAll() {
        return invoiceRepo.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public InvoiceResponse get(Long id) {
        return invoiceRepo.findById(id).map(this::toResponse)
                .orElseThrow(() -> new NotFoundException("Invoice not found"));
    }

    @Transactional
    public InvoiceResponse approve(Long id, String performedBy) {
        Invoice inv = invoiceRepo.findById(id).orElseThrow(() -> new NotFoundException("Invoice not found"));
        inv.setStatus(InvoiceStatus.APPROVED);
        audit.log("Invoice", inv.getId(), "APPROVE", performedBy, "Approved " + inv.getInvoiceNumber());
        return toResponse(inv);
    }

    @Transactional
    public InvoiceResponse markPaid(Long id, String performedBy) {
        Invoice inv = invoiceRepo.findById(id).orElseThrow(() -> new NotFoundException("Invoice not found"));
        inv.setStatus(InvoiceStatus.PAID);
        audit.log("Invoice", inv.getId(), "PAID", performedBy, "Paid " + inv.getInvoiceNumber());
        return toResponse(inv);
    }

    private InvoiceResponse toResponse(Invoice i) {
        return new InvoiceResponse(
                i.getId(), i.getInvoiceNumber(),
                i.getSupplier().getId(), i.getBuyer().getId(),
                i.getAmount(), i.getStatus(),
                i.getDueDate(), i.getDescription(),
                i.getCreatedAt(), i.getUpdatedAt()
        );
    }
}
