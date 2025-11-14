//package com.example.springboot.service;
//
//import com.example.springboot.entity.Invoice;
//import com.example.springboot.entity.Role;
//import com.example.springboot.entity.User;
//import com.example.springboot.repository.InvoiceRepository;
//import com.example.springboot.repository.UserRepository;
//import org.junit.jupiter.api.*;
//import org.mockito.*;
//
//import java.time.LocalDate;
//import java.util.Optional;
//
//import static org.mockito.Mockito.*;
//import static org.junit.jupiter.api.Assertions.*;
//
//class InvoiceServiceTest {
//
//    @Mock private InvoiceRepository invoiceRepository;
//    @Mock private UserRepository userRepository;
//    @InjectMocks private InvoiceService invoiceService;
//
//    @BeforeEach
//    void setup() { MockitoAnnotations.openMocks(this); }
//
//    @Test
//    void createInvoice_shouldSavePendingInvoice() {
//        User supplier = User.builder().id(1L).role(Role.SUPPLIER).build();
//        User buyer = User.builder().id(2L).role(Role.BUYER).build();
//
//        when(userRepository.findById(1L)).thenReturn(Optional.of(supplier));
//        when(userRepository.findById(2L)).thenReturn(Optional.of(buyer));
//
//
//        Invoice invoice = Invoice.builder().amount(1000.0).status(InvoiceStatus.PENDING).build();
//        when(invoiceRepository.save(any())).thenReturn(invoice);
//
//        Invoice saved = invoiceService.createInvoice(1L, 2L, 1000.0, LocalDate.now());
//
//        assertEquals(InvoiceStatus.PENDING, saved.getStatus());
//        verify(invoiceRepository, times(1)).save(any());
//    }
//}
