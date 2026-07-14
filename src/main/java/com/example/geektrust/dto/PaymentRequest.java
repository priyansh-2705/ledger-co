package com.example.geektrust.dto;

public class PaymentRequest {
  private String bank;
  private String borrower;
  private int amount;
  private int emiNo;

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

  public int getAmount() {
    return amount;
  }

  public void setAmount(int amount) {
    this.amount = amount;
  }

  public int getEmiNo() {
    return emiNo;
  }

  public void setEmiNo(int emiNo) {
    this.emiNo = emiNo;
  }
}
