package com.practice.boot.dto.response;

import jakarta.persistence.Column;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.Date;


@Data
@Builder
public class LoanResponse {

    private Long loanId;
    private String customerName;
    private double principalAmount;
    private double interestRate;
    private int tenureMonths;
    private String status;
    private Date createdDate;

}
