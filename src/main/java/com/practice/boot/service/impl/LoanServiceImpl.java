package com.practice.boot.service.impl;

import com.practice.boot.dto.request.LoanRequest;
import com.practice.boot.dto.response.LoanResponse;
import com.practice.boot.mapper.LoanMapper;
import com.practice.boot.model.Loan;
import com.practice.boot.repository.LoanRepository;
import com.practice.boot.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService {

    private static final Logger log = LoggerFactory.getLogger(LoanServiceImpl.class);

    private final LoanRepository loanRepository;


    @Override
    public LoanResponse createLoan(LoanRequest userRequest) {

        Loan loan = LoanMapper.toEntity(userRequest);

        Loan savedLoan = loanRepository.save(loan);
        return LoanMapper.toResponse(savedLoan);

    }

    @Override
    public LoanResponse getById(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));
        return LoanMapper.toResponse(loan);

    }

    @Override
    public List<LoanResponse> getAll() {
        return loanRepository.findAll().stream()
                .map(LoanMapper::toResponse)
                .collect(Collectors.toList());
    }
}
