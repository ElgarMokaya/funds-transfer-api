package com.api.fundstransfer.service.serviceImpl;

import com.api.fundstransfer.dto.request.CustomerRequest;
import com.api.fundstransfer.dto.response.BalanceResponse;
import com.api.fundstransfer.dto.response.CustomerResponse;
import com.api.fundstransfer.entity.Customer;
import com.api.fundstransfer.exception.CustomerAlreadyExistsException;
import com.api.fundstransfer.exception.CustomerNotFoundException;
import com.api.fundstransfer.mapping.CustomerMapper;
import com.api.fundstransfer.repository.CustomerRepository;
import com.api.fundstransfer.service.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    @Override
    public CustomerResponse createCustomer(CustomerRequest customerRequest) {

        //check if sender and receiver exists
        if (customerRepository.existsByAccountNumber(customerRequest.getAccountNumber())) {
            throw new CustomerAlreadyExistsException("customer with account number already exists");
        }
        if (customerRepository.existsByEmail(customerRequest.getEmail())) {
            throw new CustomerAlreadyExistsException("customer with email already exists");
        }
        if (customerRepository.existsByPhoneNumber(
                customerRequest.getPhoneNumber())) {

            throw new CustomerAlreadyExistsException(
                    "Phone number already registered"
            );
        }
        Customer customer = customerMapper.toEntity(customerRequest);
        var saved = customerRepository.save(customer);
        log.info("customer created successfully");


        return customerMapper.toResponse(saved);
    }

    @Override
    public BalanceResponse getBalance(String accountNumber) {
    //check if customer exists
        Customer customer = customerRepository.findByAccountNumber(accountNumber).orElseThrow(() ->
                new CustomerNotFoundException("customer not found")
        );
        return BalanceResponse.builder().name(customer.getName()).accountNumber(customer.getAccountNumber())
                .balance(customer.getBalance()).
                build();
    }

}
