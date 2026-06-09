package com.api.fundstransfer.controller;

import com.api.fundstransfer.dto.request.CustomerRequest;
import com.api.fundstransfer.dto.response.ApiResponse;
import com.api.fundstransfer.dto.response.BalanceResponse;
import com.api.fundstransfer.dto.response.CustomerResponse;
import com.api.fundstransfer.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<ApiResponse<CustomerResponse>> createCustomer(@Valid @RequestBody CustomerRequest customerRequest) {
        CustomerResponse customerResponse = customerService.createCustomer(customerRequest);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<CustomerResponse>builder()
                        .success(true)
                        .message("customer created successfully")
                        .data(customerResponse)
                        .build());
    }

    @GetMapping("/{accountNumber}/balance")
    public ResponseEntity<ApiResponse<BalanceResponse>> getBalance(@PathVariable String accountNumber) {
        BalanceResponse balanceResponse = customerService.getBalance(accountNumber);
        return ResponseEntity.ok(
                ApiResponse.<BalanceResponse>builder()
                        .success(true)
                        .message("Balance fetched successfully")
                        .data(balanceResponse)
                        .build()
        );

    }
}
