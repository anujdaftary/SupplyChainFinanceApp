//package com.scfpro.service;
//
//import com.example.springboot.entity.Role;
//import com.example.springboot.entity.User;
//import com.example.springboot.repository.UserRepository;
//import com.example.springboot.service.AuthService;
//import org.junit.jupiter.api.*;
//import org.mockito.*;
//import org.springframework.security.crypto.password.PasswordEncoder;
//
//import java.util.Optional;
//
//import static org.mockito.Mockito.*;
//import static org.junit.jupiter.api.Assertions.*;
//
//class AuthServiceTest {
//
//    @Mock private UserRepository userRepository;
//    @Mock private PasswordEncoder passwordEncoder;
//    @InjectMocks private AuthService authService;
//
//    @BeforeEach
//    void setup() { MockitoAnnotations.openMocks(this); }
//
//    @Test
//    void registerUser_shouldSaveNewUser() {
//        User user = User.builder()
//                .name("John")
//                .email("john@example.com")
//                .password("hashed")
//                .role(Role.SUPPLIER)
//                .build();
//
//        when(passwordEncoder.encode("plain123")).thenReturn("hashed");
//        when(userRepository.save(any())).thenReturn(user);
//
//        User saved = authService.register("John", "john@example.com", "plain123", Role.SUPPLIER);
//
//        assertEquals("john@example.com", saved.getEmail());
//        assertEquals(Role.SUPPLIER, saved.getRole());
//        verify(userRepository, times(1)).save(any());
//    }
//
//    @Test
//    void loginUser_shouldReturnUser_ifCredentialsMatch() {
//        User user = User.builder().email("john@example.com").password("hashed").build();
//        when(userRepository.findByEmail("john@example.com")).thenReturn(user);
//        when(passwordEncoder.matches("plain123", "hashed")).thenReturn(true);
//
//        Optional<User> result = authService.login("john@example.com", "plain123");
//
//        assertTrue(result.isPresent());
//    }
//}
