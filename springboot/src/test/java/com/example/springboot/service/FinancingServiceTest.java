//package com.example.springboot.service;
//
//import com.example.springboot.entity.FinancingRequest;
//import com.example.springboot.entity.FinancingStatus;
//import com.example.springboot.entity.Invoice;
//import com.example.springboot.entity.User;
//import com.example.springboot.repository.FinancingRequestRepository;
//import com.example.springboot.repository.InvoiceRepository;
//import com.example.springboot.repository.UserRepository;
//import org.junit.jupiter.api.*;
//import org.mockito.*;
//
//import java.time.LocalDateTime;
//import java.util.Optional;
//
//import static org.mockito.Mockito.*;
//import static org.junit.jupiter.api.Assertions.*;
//
//class FinancingServiceTest {
//
//    @Mock private FinancingRequestRepository financingRequestRepository;
//    @Mock private InvoiceRepository invoiceRepository;
//    @Mock private UserRepository userRepository;
//    @InjectMocks private FinancingService financingService;
//
//    @BeforeEach
//    void setup() { MockitoAnnotations.openMocks(this); }
//
//    @Test
//    void requestFinancing_shouldSaveRequest() {
//        Invoice invoice = Invoice.builder().id(1L).amount(5000.0).build();
//        User bank = User.builder().id(10L).role(Role.BANK).build();
//
//        when(invoiceRepository.findById(1L)).thenReturn(Optional.of(invoice));
//        when(userRepository.findById(10L)).thenReturn(Optional.of(bank));
//
//        FinancingRequest request = FinancingRequest.builder()
//                .id(100L)
//                .invoice(invoice)
//                .bank(bank)
//                .requestedAmount(5000.0)
//                .status(FinancingStatus.REQUESTED)
//                .requestDate(LocalDateTime.now())
//                .build();
//
//        when(financingRequestRepository.save(any())).thenReturn(request);
//
//        FinancingRequest saved = financingService.requestFinancing(1L, 10L, 5000.0);
//
//        assertEquals(FinancingStatus.REQUESTED, saved.getStatus());
//        verify(financingRequestRepository, times(1)).save(any());
//    }
//}
