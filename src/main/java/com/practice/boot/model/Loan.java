package com.practice.boot.model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "T_LOAN")
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long loanId;

    @Column(name = "CUSTOMER_NAME",nullable = false)
    private String customerName;

    @Column(name = "PRINCIPAL_AMOUNT",nullable = false)
    private double principalAmount;

    @Column(name = "INTEREST_RATE",nullable = false)
    private double interestRate;

    @Column(name = "TUNURE_MONTHS",nullable = false)
    private int tunureMonths;

    @Column(name = "STATUS",nullable = false)
    private String status;

    @Column(name = "CREATED_DATE",nullable = false)
    private Date createdAt;


    public Long getLoanId() {
        return loanId;
    }

    public void setLoanId(Long loanId) {
        this.loanId = loanId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getPrincipalAmount() {
        return principalAmount;
    }

    public void setPrincipalAmount(double principalAmount) {
        this.principalAmount = principalAmount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getTunureMonths() {
        return tunureMonths;
    }

    public void setTunureMonths(int tunureMonths) {
        this.tunureMonths = tunureMonths;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
}
