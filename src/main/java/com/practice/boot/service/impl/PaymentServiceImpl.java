package com.practice.boot.service.impl;


import com.practice.boot.dto.request.PaymentRequest;
import com.practice.boot.dto.response.PaymentResponse;
import com.practice.boot.model.Loan;
import com.practice.boot.model.Payment;
import com.practice.boot.repository.LoanRepository;
import com.practice.boot.repository.PaymentRespository;
import com.practice.boot.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final LoanRepository loanRepository;
    private final PaymentRespository paymentRepository;

    @Override
    public PaymentResponse createPayment(PaymentRequest paymentRequest) {
        // Find loan
        Loan loan = loanRepository.findById(paymentRequest.getLoanId())
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        Payment payment = new Payment();
        payment.setLoanId(loan.getLoanId());
        payment.setAmountPaid(paymentRequest.getAmountPaid());
        payment.setPaymentDate(new Date());

        Payment savedPayment = paymentRepository.save(payment);

        // Business rules
        double totalPaid = paymentRepository.sumPaymentsByLoanId(loan.getLoanId()); // assume repo method
        double totalExpected = loan.getPrincipalAmount() + loan.getInterestRate();

        if (totalPaid >= totalExpected) {
            loan.setStatus("CLOSED");
        } else {
            // Mock delay
            if (payment.getPaymentDate().after(loan.getCreatedAt())) {
                loan.setStatus("DEFAULTED");
            }
        }

        loanRepository.save(loan);

        // Build response
        return PaymentResponse.builder()
                .paymentId(savedPayment.getPaymentId())
                .loanId(savedPayment.getLoanId())
                .amountPaid(savedPayment.getAmountPaid())
                .paymentDate(savedPayment.getPaymentDate())
                .build();
    }

}

