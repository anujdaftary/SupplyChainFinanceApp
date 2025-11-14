package com.example.springboot.repository;

import com.example.springboot.entity.PaymentTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PaymentTransactionRepository extends JpaRepository<PaymentTransaction, Long> {

    List<PaymentTransaction> findByFinancingRequestId(Long financingRequestId);
}
