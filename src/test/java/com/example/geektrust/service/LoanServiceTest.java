package com.example.geektrust.service;

import com.example.geektrust.entities.LoanEntity;
import com.example.geektrust.entities.PaymentEntity;
import com.example.geektrust.exception.ResourceNotFoundException;
import com.example.geektrust.repository.LoanRepository;
import com.example.geektrust.repository.PaymentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoanServiceTest {

  @Mock private LoanRepository loanRepository;

  @Mock private PaymentRepository paymentRepository;

  @InjectMocks private LoanService loanService;

  private LoanEntity testLoan;

  @BeforeEach
  void setUp() {
    testLoan = new LoanEntity("AXIS", "Tom", 15000, 5, 7);
  }

  @Test
  void testProcessLoan_Success() {
    loanService.processLoan("AXIS", "Tom", 15000, 5, 7);

    ArgumentCaptor<LoanEntity> loanCaptor = ArgumentCaptor.forClass(LoanEntity.class);
    verify(loanRepository, times(1)).save(loanCaptor.capture());

    LoanEntity savedLoan = loanCaptor.getValue();
    assertEquals("AXIS", savedLoan.getBankName());
    assertEquals("Tom", savedLoan.getBorrowerName());
    assertEquals(15000, savedLoan.getPrincipal());
    assertEquals(5, savedLoan.getYears());
    assertEquals(7, savedLoan.getRate());
  }

  @Test
  void testProcessPayment_Success() {
    when(loanRepository.findByBankNameAndBorrowerName("AXIS", "Tom"))
        .thenReturn(Optional.of(testLoan));

    loanService.processPayment("AXIS", "Tom", 4000, 2);

    ArgumentCaptor<PaymentEntity> paymentCaptor = ArgumentCaptor.forClass(PaymentEntity.class);
    verify(paymentRepository, times(1)).save(paymentCaptor.capture());

    PaymentEntity savedPayment = paymentCaptor.getValue();
    assertEquals(4000, savedPayment.getAmount());
    assertEquals(2, savedPayment.getEmiNo());
  }

  @Test
  void testProcessPayment_NotFound() {
    when(loanRepository.findByBankNameAndBorrowerName("AXIS", "Unknown"))
        .thenReturn(Optional.empty());

    ResourceNotFoundException exception =
        assertThrows(
            ResourceNotFoundException.class,
            () -> loanService.processPayment("AXIS", "Unknown", 4000, 2));

    assertEquals("Loan not found", exception.getMessage());
    verify(paymentRepository, never()).save(any());
  }

  @Test
  void testGetBalance_Success_NoExtraPayments() {
    when(loanRepository.findByBankNameAndBorrowerName("AXIS", "Tom"))
        .thenReturn(Optional.of(testLoan));
    when(paymentRepository.findByLoan(testLoan)).thenReturn(List.of());

    String result = loanService.getBalance("AXIS", "Tom", 0);
    assertEquals("AXIS Tom 0 60", result);
  }

  @Test
    void testGetBalance_Success_WithExtraPayment() {
        when(loanRepository.findByBankNameAndBorrowerName("AXIS", "Tom"))
                .thenReturn(Optional.of(testLoan));
                
        PaymentEntity payment = new PaymentEntity(testLoan, 4000, 2);
        when(paymentRepository.findByLoan(testLoan)).thenReturn(Arrays.asList(payment));

        // Checking balance at EMI 2
        String result = loanService.getBalance("AXIS", "Tom", 2);
        
        // Expected Math:
        // Total Amount: 20250
        // EMI Amount: 338
        // At EMI 2: Paid = (2 * 338) + 4000 = 4676
        // Remaining = 20250 - 4676 = 15574
        // Remaining EMIs = ceil(15574 / 338) = 47
        assertEquals("AXIS Tom 4676 47", result);
    }

    @Test
    void testGetBalance_Success_Overpayment() {
        when(loanRepository.findByBankNameAndBorrowerName("AXIS", "Tom"))
                .thenReturn(Optional.of(testLoan));
                
        // User pays 50000 (which is way more than the 20250 total balance)
        PaymentEntity payment = new PaymentEntity(testLoan, 50000, 2);
        when(paymentRepository.findByLoan(testLoan)).thenReturn(Arrays.asList(payment));

        // Checking balance at EMI 2
        String result = loanService.getBalance("AXIS", "Tom", 2);
        
        // Expected Math: 
        // Total Amount: 20250
        // amountPaid should cap at 20250, preventing negative remaining balance.
        // Remaining EMIs should be 0.
        assertEquals("AXIS Tom 20250 0", result);
    }

  @Test
  void testGetBalance_NotFound() {
    when(loanRepository.findByBankNameAndBorrowerName("AXIS", "Unknown"))
        .thenReturn(Optional.empty());

    ResourceNotFoundException exception =
        assertThrows(
            ResourceNotFoundException.class, () -> loanService.getBalance("AXIS", "Unknown", 5));

    assertEquals("Loan not found", exception.getMessage());
  }
}
