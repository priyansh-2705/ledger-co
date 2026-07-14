package com.example.geektrust.repository;

import com.example.geektrust.entities.LoanEntity;
import com.example.geektrust.entities.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<PaymentEntity, Long> {
  List<PaymentEntity> findByLoan(LoanEntity loan);
}
