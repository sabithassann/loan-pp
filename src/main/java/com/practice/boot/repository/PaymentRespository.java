package com.practice.boot.repository;

import com.practice.boot.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface PaymentRespository extends JpaRepository<Payment, Long> {

    @Query("SELECT COALESCE(SUM(p.amountPaid), 0) FROM Payment p WHERE p.loanId = :loanId")
    double sumPaymentsByLoanId(Long loanId);

}
