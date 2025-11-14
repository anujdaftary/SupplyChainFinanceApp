package com.example.springboot.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuditLogDto {

    private Long id;
    private String entityName;
    private Long entityId;
    private String action;
    private String performedBy;
    private LocalDateTime timestamp;
    private String details;
}
