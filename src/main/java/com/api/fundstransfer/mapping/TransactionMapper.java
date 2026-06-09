package com.api.fundstransfer.mapping;

import com.api.fundstransfer.dto.request.TransactionRequest;
import com.api.fundstransfer.entity.Transaction;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TransactionMapper {
    Transaction toEntity(TransactionRequest  transactionRequest);
}
