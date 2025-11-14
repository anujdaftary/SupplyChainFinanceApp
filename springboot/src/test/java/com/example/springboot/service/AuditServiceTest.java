//package com.example.springboot.service;
//
//import com.example.springboot.entity.AuditLog;
//import com.example.springboot.repository.AuditLogRepository;
//import org.junit.jupiter.api.*;
//import org.mockito.*;
//
//import java.time.LocalDateTime;
//
//import static org.mockito.Mockito.*;
//import static org.junit.jupiter.api.Assertions.*;
//
//class AuditServiceTest {
//
//    @Mock private AuditLogRepository auditLogRepository;
//    @InjectMocks private AuditService auditService;
//
//    @BeforeEach
//    void setup() { MockitoAnnotations.openMocks(this); }
//
//    @Test
//    void logAction_shouldSaveLog() {
//        AuditLog log = AuditLog.builder()
//                .id(1L)
//                .action("CREATE_INVOICE")
//                .performedBy("admin")
//                .timestamp(LocalDateTime.now())
//                .details("Invoice created with ID=100")
//                .build();
//
//        when(auditLogRepository.save(any())).thenReturn(log);
//
//        AuditLog saved = auditService.logAction("CREATE_INVOICE", "admin", "Invoice created with ID=100");
//
//        assertEquals("CREATE_INVOICE", saved.getAction());
//        verify(auditLogRepository, times(1)).save(any());
//    }
//}
