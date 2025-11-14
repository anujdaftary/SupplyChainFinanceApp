package com.example.springboot.service;

import com.example.springboot.dto.FinancingRequestDto;
import com.example.springboot.dto.FinancingResponseDto;
import com.example.springboot.dto.PaymentTransactionResponseDto;
import com.example.springboot.entity.*;
import com.example.springboot.exception.BadRequestException;
import com.example.springboot.exception.NotFoundException;
import com.example.springboot.repository.FinancingRequestRepository;
import com.example.springboot.repository.InvoiceRepository;
import com.example.springboot.repository.PaymentTransactionRepository;
import com.example.springboot.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;

@Service
public class FinancingService {

    private final FinancingRequestRepository frRepo;
    private final InvoiceRepository invoiceRepo;
    private final UserRepository userRepo;
    private final PaymentTransactionRepository txRepo;
    private final AuditLogService audit;

    public FinancingService(FinancingRequestRepository frRepo, InvoiceRepository invoiceRepo,
                            UserRepository userRepo, PaymentTransactionRepository txRepo,
                            AuditLogService audit) {
        this.frRepo = frRepo;
        this.invoiceRepo = invoiceRepo;
        this.userRepo = userRepo;
        this.txRepo = txRepo;
        this.audit = audit;
    }

    @Transactional
    public FinancingResponseDto request(FinancingRequestDto dto, String performedBy) {
        Invoice invoice = invoiceRepo.findById(dto.getInvoiceId())
                .orElseThrow(() -> new NotFoundException("Invoice not found"));

        FinancingRequest fr = FinancingRequest.builder()
                .invoice(invoice)
                .requestedAmount(dto.getRequestedAmount())
                .status(FinancingStatus.REQUESTED)
                .build();

        if (dto.getFinancierId() != null) {
            User fin = userRepo.findById(dto.getFinancierId())
                    .orElseThrow(() -> new NotFoundException("Financier not found"));
            if (fin.getRole() != Role.FINANCIER) throw new BadRequestException("financierId is not FINANCIER");
            fr.setFinancier(fin);
        }

        frRepo.save(fr);
        audit.log("FinancingRequest", fr.getId(), "REQUEST", performedBy, "Requested for invoice " + invoice.getInvoiceNumber());
        return toResponse(fr);
    }

    @Transactional
    public FinancingResponseDto approve(Long requestId, BigDecimal approvedAmount, Long financierId, String performedBy) {
        FinancingRequest fr = frRepo.findById(requestId)
                .orElseThrow(() -> new NotFoundException("FinancingRequest not found"));

        User fin = userRepo.findById(financierId)
                .orElseThrow(() -> new NotFoundException("Financier not found"));
        if (fin.getRole() != Role.FINANCIER) throw new BadRequestException("financierId is not FINANCIER");

        fr.setFinancier(fin);
        fr.setApprovedAmount(approvedAmount != null ? approvedAmount : fr.getRequestedAmount());
        fr.setStatus(FinancingStatus.APPROVED);

        frRepo.save(fr);
        audit.log("FinancingRequest", fr.getId(), "APPROVE", performedBy, "Approved amount " + fr.getApprovedAmount());
        return toResponse(fr);
    }

    @Transactional
    public PaymentTransactionResponseDto disburse(Long requestId, BigDecimal amount, String performedBy) {
        FinancingRequest fr = frRepo.findById(requestId)
                .orElseThrow(() -> new NotFoundException("FinancingRequest not found"));
        if (fr.getStatus() != FinancingStatus.APPROVED) throw new BadRequestException("Request is not APPROVED");

        PaymentTransaction tx = txRepo.save(PaymentTransaction.builder()
                .financingRequest(fr)
                .amount(amount != null ? amount : fr.getApprovedAmount())
                .type("DISBURSEMENT").status("SUCCESS").build());

        fr.setStatus(FinancingStatus.DISBURSED);

        audit.log("FinancingRequest", fr.getId(), "DISBURSE", performedBy, "Disbursed " + tx.getAmount());
        audit.log("PaymentTransaction", tx.getId(), "CREATE", performedBy, "Disbursement success");
        return new PaymentTransactionResponseDto(tx.getId(), fr.getId(), tx.getAmount(), tx.getType(), tx.getStatus(), tx.getTimestamp());
    }

    @Transactional
    public PaymentTransactionResponseDto settle(Long requestId, BigDecimal amount, String performedBy) {
        FinancingRequest fr = frRepo.findById(requestId)
                .orElseThrow(() -> new NotFoundException("FinancingRequest not found"));
        if (fr.getStatus() != FinancingStatus.DISBURSED) throw new BadRequestException("Request is not DISBURSED");

        PaymentTransaction tx = txRepo.save(PaymentTransaction.builder()
                .financingRequest(fr)
                .amount(amount != null ? amount : fr.getApprovedAmount())
                .type("REPAYMENT").status("SUCCESS").build());

        fr.setStatus(FinancingStatus.SETTLED);
        var inv = fr.getInvoice();
        inv.setStatus(InvoiceStatus.SETTLED);

        audit.log("FinancingRequest", fr.getId(), "SETTLE", performedBy, "Settled " + tx.getAmount());
        audit.log("PaymentTransaction", tx.getId(), "CREATE", performedBy, "Repayment success");
        return new PaymentTransactionResponseDto(tx.getId(), fr.getId(), tx.getAmount(), tx.getType(), tx.getStatus(), tx.getTimestamp());
    }

    private FinancingResponseDto toResponse(FinancingRequest fr) {
        return new FinancingResponseDto(
                fr.getId(),
                fr.getInvoice().getId(),
                fr.getFinancier() != null ? fr.getFinancier().getId() : null,
                fr.getRequestedAmount(),
                fr.getApprovedAmount(),
                fr.getStatus(),
                fr.getCreatedAt(),
                fr.getUpdatedAt()
        );
    }
}
