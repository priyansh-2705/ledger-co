package com.example.geektrust.entities;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.JoinColumn;
import javax.persistence.Table;

@Entity
@Table(name = "payment")
public class PaymentEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private int amount;
  private int emiNo;

  @ManyToOne
  @JoinColumn(name = "loan_id", nullable = false)
  private LoanEntity loan;

  protected PaymentEntity() {}

  public PaymentEntity(LoanEntity loan, int amount, int emiNo) {
    this.loan = loan;
    this.amount = amount;
    this.emiNo = emiNo;
  }

  public Long getId() {
    return id;
  }

  public int getAmount() {
    return amount;
  }

  public int getEmiNo() {
    return emiNo;
  }

  public LoanEntity getLoan() {
    return loan;
  }
}
