package com.practice.boot.controller;


import com.practice.boot.dto.request.LoanRequest;
import com.practice.boot.dto.request.PaymentRequest;
import com.practice.boot.service.LoanService;
import com.practice.boot.service.PaymentService;
import com.practice.boot.util.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/management")
public class ManagementController {

    private final LoanService loanService;
    private final PaymentService paymentService;


    @PostMapping(value = "loans",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse> addUser(@Valid @RequestBody LoanRequest loanRequest){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(loanService.createLoan(loanRequest),"Loan created"));
    }

//    @RequestParam(defaultValue = "0") int page,
//    @RequestParam(defaultValue = "10") int size,
//    @RequestParam(required = false) String status

    @GetMapping(value = "loans")
    public ResponseEntity<ApiResponse> getAllLoan(){

        //Pageable pageable =  PageRequest.of(page, size);
        return ResponseEntity.ok(ApiResponse.success(loanService.getAll(),"Loan Fetch Successfully"));
    }

    @PostMapping(value = "payments",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse> updateUser(@Valid @RequestBody PaymentRequest paymentRequest){
        return ResponseEntity.ok(ApiResponse.success(paymentService.createPayment(paymentRequest),"Payment created Successfully"));
    }

    @GetMapping(value = "loans/{id}/summary",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse> getLoanSummary(@PathVariable Long loanId){
        return ResponseEntity.ok(ApiResponse.success(loanService.getById(loanId),"Loan Fetch Successfully"));
    }
}
