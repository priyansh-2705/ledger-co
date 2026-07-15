package com.example.geektrust.controller;

import com.example.geektrust.dto.LoanRequest;
import com.example.geektrust.dto.PaymentRequest;
import com.example.geektrust.exception.ResourceNotFoundException;
import com.example.geektrust.service.LoanService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

  private final LoanService loanService;

  public LoanController(LoanService loanService) {
    this.loanService = loanService;
  }

  @PostMapping("/create")
  public ResponseEntity<String> createLoan(@Valid @RequestBody LoanRequest request) {
    loanService.processLoan(
        request.getBank(),
        request.getBorrower(),
        request.getPrincipal(),
        request.getYears(),
        request.getRate());
    return new ResponseEntity<>("Loan created successfully!", HttpStatus.CREATED);
  }

  @PostMapping("/payment")
  public ResponseEntity<String> makePayment(@Valid @RequestBody PaymentRequest request) {
    try {
      loanService.processPayment(
          request.getBank(), request.getBorrower(),
          request.getAmount(), request.getEmiNo());
      return new ResponseEntity<>("Payment processed successfully!", HttpStatus.OK);
    } catch (ResourceNotFoundException e) {
      return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
    }
  }

  @GetMapping("/balance")
  public ResponseEntity<String> getBalance(
      @RequestParam String bank, @RequestParam String borrower, @RequestParam int emiNo) {
    try {
      String balanceString = loanService.getBalance(bank, borrower, emiNo);
      return new ResponseEntity<>(balanceString, HttpStatus.OK);
    } catch (ResourceNotFoundException e) {
      return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
    }
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<String> handleValidationExceptions(MethodArgumentNotValidException ex) {
    return new ResponseEntity<>("Invalid input parameters provided", HttpStatus.BAD_REQUEST);
  }
}
