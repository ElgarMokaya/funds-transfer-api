package com.api.fundstransfer.service.serviceImpl;

import com.api.fundstransfer.dto.request.TransactionRequest;
import com.api.fundstransfer.entity.Customer;
import com.api.fundstransfer.entity.Transaction;
import com.api.fundstransfer.exception.CustomerNotFoundException;
import com.api.fundstransfer.exception.InsufficientBalanceException;
import com.api.fundstransfer.exception.InvalidTransferException;
import com.api.fundstransfer.mapping.TransactionMapper;
import com.api.fundstransfer.repository.CustomerRepository;
import com.api.fundstransfer.repository.TransactionRepository;
import com.api.fundstransfer.service.TransactionService;
import com.api.fundstransfer.util.TransactionUtils;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;


@Service
@Slf4j
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {
    private final CustomerRepository customerRepository;
    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;

    @Override
    @Transactional
    public void transferFunds(TransactionRequest transactionRequest) {

        //validate the transaction request
        validateTransferRequest(transactionRequest);

        Customer sender = customerRepository.findByAccountNumber(transactionRequest.getFromAccount())
                .orElseThrow(() -> new CustomerNotFoundException(
                        "Sender account [" + transactionRequest.getFromAccount() + "] does not exist"
                ));
        Customer receiver = customerRepository.findByAccountNumber(transactionRequest.getToAccount())
                .orElseThrow(() -> new CustomerNotFoundException(
                        "Receiver account [" + transactionRequest.getToAccount() + "] does not exist"
                ));

        validateSufficientBalance(sender, transactionRequest.getAmount());
        sender.setBalance(TransactionUtils.debit(sender.getBalance(), transactionRequest.getAmount()));
        receiver.setBalance(TransactionUtils.credit(receiver.getBalance(), transactionRequest.getAmount()));
        customerRepository.save(sender);
        customerRepository.save(receiver);
        Transaction transaction = transactionMapper.toEntity(transactionRequest);
        transaction.setSender(sender);
        transaction.setReceiver(receiver);
        transactionRepository.save(transaction);

    }

    private void validateTransferRequest(
            TransactionRequest request) {

        if (request.getFromAccount()
                .equals(request.getToAccount())) {

            throw new InvalidTransferException(
                    "Source and destination accounts cannot be the same"
            );
        }

        if (request.getAmount() == null
                || request.getAmount()
                .compareTo(BigDecimal.ZERO) <= 0) {

            throw new InvalidTransferException(
                    "Transfer amount must be greater than zero"
            );
        }
    }

    private void validateSufficientBalance(Customer sender, BigDecimal amount) {
        BigDecimal minimumRequiredBalance = BigDecimal.ZERO;

        if (sender.getBalance().compareTo(minimumRequiredBalance) <= 0) {
            throw new InsufficientBalanceException(
                    String.format("Transaction blocked. Account %s is at or below the minimum allowed balance.", sender.getAccountNumber())
            );
        }

        BigDecimal potentialNewBalance = sender.getBalance().subtract(amount);
        if (potentialNewBalance.compareTo(minimumRequiredBalance) < 0) {
            throw new InsufficientBalanceException(
                    String.format("Insufficient funds. This transaction would drop account %s below the minimum required balance of %s.",
                            sender.getAccountNumber(), minimumRequiredBalance)
            );
        }
    }

}
