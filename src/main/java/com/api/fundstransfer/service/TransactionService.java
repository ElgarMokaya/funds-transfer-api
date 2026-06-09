package com.api.fundstransfer.service;

import com.api.fundstransfer.dto.request.TransactionRequest;

public interface TransactionService {
    void transferFunds(TransactionRequest transactionRequest);
}
