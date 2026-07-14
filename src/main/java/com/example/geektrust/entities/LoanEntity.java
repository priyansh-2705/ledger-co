package com.example.geektrust.entities;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "loan")
public class LoanEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String bankName;
  private String borrowerName;
  private int principal;
  private int years;
  private int rate;
  private int totalAmount;
  private int emiAmount;

  protected LoanEntity() {}

  public LoanEntity(String bankName, String borrowerName, int principal, int years, int rate) {
    this.bankName = bankName;
    this.borrowerName = borrowerName;
    this.principal = principal;
    this.years = years;
    this.rate = rate;

    double interest = (principal * years * rate) / 100.0;
    this.totalAmount = (int) Math.ceil(principal + interest);

    int totalMonths = years * 12;
    this.emiAmount = (int) Math.ceil((double) this.totalAmount / totalMonths);
  }

  public Long getId() {
    return id;
  }

  public String getBankName() {
    return bankName;
  }

  public String getBorrowerName() {
    return borrowerName;
  }

  public int getPrincipal() {
    return principal;
  }

  public int getYears() {
    return years;
  }

  public int getRate() {
    return rate;
  }

  public int getTotalAmount() {
    return totalAmount;
  }

  public int getEmiAmount() {
    return emiAmount;
  }
}
