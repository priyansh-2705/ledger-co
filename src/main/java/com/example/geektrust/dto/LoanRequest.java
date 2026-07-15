package com.example.geektrust.dto;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

public class LoanRequest {
  
  @NotBlank(message = "Bank name cannot be blank")
  private String bank;
  
  @NotBlank(message = "Borrower name cannot be blank")
  private String borrower;
  
  @NotNull(message = "Principal cannot be null")
  @Min(value = 0, message = "Principal cannot be negative")
  private Integer principal;
  
  @NotNull(message = "Years cannot be null")
  @Min(value = 0, message = "Years cannot be negative")
  private Integer years;
  
  @NotNull(message = "Rate cannot be null")
  @Min(value = 0, message = "Rate cannot be negative")
  private Integer rate;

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

  public Integer getPrincipal() {
    return principal;
  }

  public void setPrincipal(Integer principal) {
    this.principal = principal;
  }

  public Integer getYears() {
    return years;
  }

  public void setYears(Integer years) {
    this.years = years;
  }

  public Integer getRate() {
    return rate;
  }

  public void setRate(Integer rate) {
    this.rate = rate;
  }
}
