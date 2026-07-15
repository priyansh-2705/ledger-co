package com.example.geektrust.dto;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

public class PaymentRequest {
  
  @NotBlank(message = "Bank name cannot be blank")
  private String bank;
  
  @NotBlank(message = "Borrower name cannot be blank")
  private String borrower;
  
  @NotNull(message = "Amount cannot be null")
  @Min(value = 0, message = "Amount cannot be negative")
  private Integer amount;
  
  @NotNull(message = "EMI number cannot be null")
  @Min(value = 0, message = "EMI number cannot be negative")
  private Integer emiNo;

  public String getBank() {
    return bank;
  }

  public void setBank(String bank) {
    this.bank = bank;
  }

  public String getBorrower() {
    return borrower;
  }

  public void setBorrower(String borrower) {
    this.borrower = borrower;
  }

  public Integer getAmount() {
    return amount;
  }

  public void setAmount(Integer amount) {
    this.amount = amount;
  }

  public Integer getEmiNo() {
    return emiNo;
  }

  public void setEmiNo(Integer emiNo) {
    this.emiNo = emiNo;
  }
}
