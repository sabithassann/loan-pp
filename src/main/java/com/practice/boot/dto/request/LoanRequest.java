package com.practice.boot.dto.request;

import lombok.Data;

@Data
public class LoanRequest {
    private String customerName;
    private double principalAmount;
    private double interestRate;
    private int tunureMonths;

}
