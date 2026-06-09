package com.api.fundstransfer.mapping;

import com.api.fundstransfer.dto.request.CustomerRequest;
import com.api.fundstransfer.dto.response.CustomerResponse;
import com.api.fundstransfer.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CustomerMapper {
    Customer toEntity(CustomerRequest customerRequest);
    CustomerResponse toResponse(Customer customer);
}
