package com.example.geektrust.dto;

public class LoanRequest {
  private String bank;
  private String borrower;
  private int principal;
  private int years;
  private int rate;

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

  public int getPrincipal() {
    return principal;
  }

  public void setPrincipal(int principal) {
    this.principal = principal;
  }

  public int getYears() {
    return years;
  }

  public void setYears(int years) {
    this.years = years;
  }

  public int getRate() {
    return rate;
  }

  public void setRate(int rate) {
    this.rate = rate;
  }
}
