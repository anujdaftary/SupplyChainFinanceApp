package com.example.springboot.repository;

import com.example.springboot.entity.FinancingRequest;
import com.example.springboot.entity.FinancingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FinancingRequestRepository extends JpaRepository<FinancingRequest, Long> {

    List<FinancingRequest> findByInvoiceId(Long invoiceId);

    List<FinancingRequest> findByFinancierId(Long financierId);

    List<FinancingRequest> findByStatus(FinancingStatus status);
}
