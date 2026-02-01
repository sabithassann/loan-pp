package com.practice.boot.service;

import com.practice.boot.dto.request.PaymentRequest;
import com.practice.boot.dto.response.PaymentResponse;

public interface PaymentService {

    PaymentResponse createPayment(PaymentRequest paymentRequest);
}
