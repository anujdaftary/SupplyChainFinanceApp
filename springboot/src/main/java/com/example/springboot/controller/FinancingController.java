package com.example.springboot.controller;

import com.example.springboot.dto.FinancingRequestDto;
import com.example.springboot.dto.FinancingResponseDto;
import com.example.springboot.dto.PaymentTransactionResponseDto;
import com.example.springboot.service.FinancingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.security.Principal;

@RestController
@RequestMapping("/api/financing")
public class FinancingController {

    private final FinancingService service;
    public FinancingController(FinancingService service) {
        this.service = service;
    }

    @PostMapping("/request")
    public ResponseEntity<FinancingResponseDto> request(@RequestBody FinancingRequestDto dto, Principal p) {
        return ResponseEntity.ok(service.request(dto, p != null ? p.getName() : "system"));
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<FinancingResponseDto> approve(@PathVariable Long id,
                                                        @RequestParam(required=false) BigDecimal approvedAmount,
                                                        @RequestParam Long financierId,
                                                        Principal p) {
        return ResponseEntity.ok(service.approve(id, approvedAmount, financierId, p != null ? p.getName() : "system"));
    }

    @PostMapping("/{id}/disburse")
    public ResponseEntity<PaymentTransactionResponseDto> disburse(@PathVariable Long id,
                                                                  @RequestParam(required=false) BigDecimal amount,
                                                                  Principal p) {
        return ResponseEntity.ok(service.disburse(id, amount, p != null ? p.getName() : "system"));
    }

    @PostMapping("/{id}/settle")
    public ResponseEntity<PaymentTransactionResponseDto> settle(@PathVariable Long id,
                                                                @RequestParam(required=false) BigDecimal amount,
                                                                Principal p) {
        return ResponseEntity.ok(service.settle(id, amount, p != null ? p.getName() : "system"));
    }
}
