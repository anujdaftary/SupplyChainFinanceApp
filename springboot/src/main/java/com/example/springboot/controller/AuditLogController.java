package com.example.springboot.controller;

import com.example.springboot.dto.AuditLogDto;
import com.example.springboot.repository.AuditLogRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/audit")
public class AuditLogController {

    private final AuditLogRepository repo;
    public AuditLogController(AuditLogRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public ResponseEntity<List<AuditLogDto>> all() {
        List<AuditLogDto> list = repo.findAll().stream()
                .map(a -> new AuditLogDto(a.getId(), a.getEntityName(), a.getEntityId(), a.getAction(), a.getPerformedBy(), a.getTimestamp(), a.getDetails()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{entity}/{id}")
    public ResponseEntity<List<AuditLogDto>> byEntity(@PathVariable String entity, @PathVariable Long id) {
        var list = repo.findByEntityNameAndEntityId(entity, id).stream()
                .map(a -> new AuditLogDto(a.getId(), a.getEntityName(), a.getEntityId(), a.getAction(), a.getPerformedBy(), a.getTimestamp(), a.getDetails()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }
}
