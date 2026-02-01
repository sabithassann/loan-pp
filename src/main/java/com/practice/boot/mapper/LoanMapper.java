package com.practice.boot.mapper;

import com.practice.boot.dto.request.LoanRequest;
import com.practice.boot.dto.response.LoanResponse;
import com.practice.boot.model.Loan;

import java.util.Date;

public class LoanMapper {
    public static Loan toEntity(LoanRequest loanRequest) {
        Loan loan = new Loan();
        loan.setCustomerName(loanRequest.getCustomerName());
        loan.setPrincipalAmount(loanRequest.getPrincipalAmount());
        loan.setInterestRate(loanRequest.getInterestRate());
        loan.setTunureMonths(loanRequest.getTunureMonths());
        loan.setStatus("ACTIVE");
        loan.setCreatedAt(new Date());

        double totalExpected = loan.getPrincipalAmount() + loan.getInterestRate();
        double emi = totalExpected / loan.getTunureMonths();//emi number store


        return loan;
    }

    public static LoanResponse toResponse(Loan loan) {
        return LoanResponse.builder()
                .loanId(loan.getLoanId())
                .customerName(loan.getCustomerName())
                .principalAmount(loan.getPrincipalAmount())
                .interestRate(loan.getInterestRate())
                .tenureMonths(loan.getTunureMonths())
                .status(loan.getStatus())
                .createdDate(loan.getCreatedAt())

                .build();
    }





}
