package com.practice.boot.service;

import com.practice.boot.dto.request.LoanRequest;
import com.practice.boot.dto.response.LoanResponse;

import java.util.List;

public interface LoanService {
    LoanResponse createLoan(LoanRequest userRequest);
    LoanResponse getById(Long loanId);

    List<LoanResponse> getAll();


}
