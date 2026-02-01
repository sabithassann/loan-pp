package com.practice.boot.dto.request;


import lombok.Data;

@Data
public class PaymentRequest {
    private Long paymentId;
    private Long loanId;
    private double amountPaid;

}
