package com.example.geektrust.service;

import com.example.geektrust.entities.LoanEntity;
import com.example.geektrust.entities.PaymentEntity;
import com.example.geektrust.exception.ResourceNotFoundException;
import com.example.geektrust.repository.LoanRepository;
import com.example.geektrust.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LoanService {
  private final LoanRepository loanRepository;
  private final PaymentRepository paymentRepository;

  public LoanService(LoanRepository loanRepository, PaymentRepository paymentRepository) {
    this.loanRepository = loanRepository;
    this.paymentRepository = paymentRepository;
  }

  public void processLoan(
      String bankName, String borrowerName, int principal, int years, int rate) {
    LoanEntity loan = new LoanEntity(bankName, borrowerName, principal, years, rate);
    loanRepository.save(loan);
  }

  public void processPayment(String bankName, String borrowerName, int amount, int emiNo) {
    Optional<LoanEntity> optionalLoan =
        loanRepository.findByBankNameAndBorrowerName(bankName, borrowerName);
    if (!optionalLoan.isPresent()) {
      throw new ResourceNotFoundException("Loan not found");
    }
    LoanEntity loan = optionalLoan.get();

    PaymentEntity payment = new PaymentEntity(loan, amount, emiNo);
    paymentRepository.save(payment);
  }

  public String getBalance(String bankName, String borrowerName, int emiNo) {
    Optional<LoanEntity> optionalLoan =
        loanRepository.findByBankNameAndBorrowerName(bankName, borrowerName);
    if (!optionalLoan.isPresent()) {
      throw new ResourceNotFoundException("Loan not found");
    }
    LoanEntity loan = optionalLoan.get();

    List<PaymentEntity> payments = paymentRepository.findByLoan(loan);

    int totalLumpSum = 0;
    for (PaymentEntity p : payments) {
      if (p.getEmiNo() <= emiNo) {
        totalLumpSum += p.getAmount();
      }
    }

    int amountPaid = (emiNo * loan.getEmiAmount()) + totalLumpSum;
    amountPaid = Math.min(amountPaid, loan.getTotalAmount());

    int amountRemaining = loan.getTotalAmount() - amountPaid;
    int remainingEmis = (int) Math.ceil((double) amountRemaining / loan.getEmiAmount());

    return bankName + " " + borrowerName + " " + amountPaid + " " + remainingEmis;
  }
}
