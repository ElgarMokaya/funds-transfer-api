package com.api.fundstransfer.service;

import com.api.fundstransfer.dto.request.CustomerRequest;
import com.api.fundstransfer.dto.response.BalanceResponse;
import com.api.fundstransfer.dto.response.CustomerResponse;

public interface CustomerService  {
    CustomerResponse createCustomer(CustomerRequest customerRequest);
    BalanceResponse getBalance(String accountNumber);
}
