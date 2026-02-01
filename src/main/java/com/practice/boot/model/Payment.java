package com.practice.boot.model;


import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "T_PAYMENT")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long paymentId;


    @Column(name = "LOAN_ID")
    private Long loanId;

    @Column(name = "AMOUNT_PAID")
    private double amountPaid;

    @Column(name = "PAYMENT_DATE")
    private Date paymentDate;


    public Long getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }

    public Long getLoanId() {
        return loanId;
    }

    public void setLoanId(Long loanId) {
        this.loanId = loanId;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }

    public Date getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }
}
