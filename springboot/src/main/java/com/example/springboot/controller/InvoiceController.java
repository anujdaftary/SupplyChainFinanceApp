package com.example.springboot.controller;

import com.example.springboot.dto.InvoiceRequest;
import com.example.springboot.dto.InvoiceResponse;
import com.example.springboot.service.InvoiceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/invoices")
public class InvoiceController {

    private final InvoiceService service;
    public InvoiceController(InvoiceService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<InvoiceResponse> create(@RequestBody InvoiceRequest req, Principal principal) {
        return ResponseEntity.ok(service.create(req, principal != null ? principal.getName() : "system"));
    }

    @GetMapping
    public ResponseEntity<List<InvoiceResponse>> list() {
        return ResponseEntity.ok(service.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InvoiceResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.get(id));
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<InvoiceResponse> approve(@PathVariable Long id, Principal principal) {
        return ResponseEntity.ok(service.approve(id, principal != null ? principal.getName() : "system"));
    }

    @PutMapping("/{id}/paid")
    public ResponseEntity<InvoiceResponse> markPaid(@PathVariable Long id, Principal principal) {
        return ResponseEntity.ok(service.markPaid(id, principal != null ? principal.getName() : "system"));
    }
}
