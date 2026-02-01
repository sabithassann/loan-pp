package com.practice.boot.dto.response;

import jakarta.persistence.Column;
import lombok.Builder;
import lombok.Data;

import java.util.Date;


@Data
@Builder
public class PaymentResponse {

    private Long paymentId;


    private Long loanId;

    private double amountPaid;

    private Date paymentDate;
}
