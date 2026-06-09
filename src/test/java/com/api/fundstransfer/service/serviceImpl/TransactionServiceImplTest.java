package com.api.fundstransfer.service.serviceImpl;

import com.api.fundstransfer.dto.request.TransactionRequest;
import com.api.fundstransfer.entity.Customer;
import com.api.fundstransfer.exception.InsufficientBalanceException;
import com.api.fundstransfer.mapping.CustomerMapper;
import com.api.fundstransfer.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class TransactionServiceImplTest {

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private CustomerMapper customerMapper;

    @InjectMocks
    private TransactionServiceImpl transactionService;
    @Test
    void shouldThrowExceptionWhenBalanceIsInsufficient() {

        Customer sender =
                Customer.builder()
                        .accountNumber("ACC1001")
                        .balance(BigDecimal.valueOf(500))
                        .build();

        Customer receiver =
                Customer.builder()
                        .accountNumber("ACC1002")
                        .balance(BigDecimal.valueOf(1000))
                        .build();

        TransactionRequest request =
                TransactionRequest.builder()
                        .fromAccount("ACC1001")
                        .toAccount("ACC1002")
                        .amount(BigDecimal.valueOf(1000))
                        .build();

        when(customerRepository.findByAccountNumber("ACC1001"))
                .thenReturn(Optional.of(sender));

        when(customerRepository.findByAccountNumber("ACC1002"))
                .thenReturn(Optional.of(receiver));

        assertThrows(
                InsufficientBalanceException.class,
                () -> transactionService.transferFunds(request)
        );
    }
}
