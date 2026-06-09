package com.api.fundstransfer.controller;

import com.api.fundstransfer.dto.request.TransactionRequest;
import com.api.fundstransfer.dto.response.ApiResponse;
import com.api.fundstransfer.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {
    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<ApiResponse<Object>>
    transferFunds(
            @Valid @RequestBody TransactionRequest request) {

        transactionService.transferFunds(request);

        return ResponseEntity.ok(
                ApiResponse.builder()
                        .success(true)
                        .message("Transfer completed successfully")
                        .data(null)
                        .build()
        );
    }
}
