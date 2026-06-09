package com.api.fundstransfer.service.serviceImpl;

import com.api.fundstransfer.dto.request.CustomerRequest;
import com.api.fundstransfer.dto.response.CustomerResponse;
import com.api.fundstransfer.entity.Customer;
import com.api.fundstransfer.mapping.CustomerMapper;
import com.api.fundstransfer.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CustomerServiceImplTest {

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private CustomerMapper customerMapper;

    @InjectMocks
    private CustomerServiceImpl customerService;

    @Test
    void shouldCreateCustomerSuccessfully() {

        CustomerRequest request =
                CustomerRequest.builder()
                        .name("John Doe")
                        .accountNumber("ACC1001")
                        .email("john@gmail.com")
                        .phoneNumber("0712345678")
                        .balance(BigDecimal.valueOf(5000))
                        .build();

        Customer customer =
                Customer.builder()
                        .name("John Doe")
                        .accountNumber("ACC1001")
                        .email("john@gmail.com")
                        .phoneNumber("0712345678")
                        .balance(BigDecimal.valueOf(5000))
                        .build();

        CustomerResponse response =
                CustomerResponse.builder()
                        .accountNumber("ACC1001")
                        .build();

        when(customerRepository.existsByEmail(anyString()))
                .thenReturn(false);

        when(customerRepository.existsByAccountNumber(anyString()))
                .thenReturn(false);

        when(customerMapper.toEntity(request))
                .thenReturn(customer);

        when(customerRepository.save(customer))
                .thenReturn(customer);

        when(customerMapper.toResponse(customer))
                .thenReturn(response);

        CustomerResponse result =
                customerService.createCustomer(request);

        assertNotNull(result);

        verify(customerRepository)
                .save(customer);
    }
}
