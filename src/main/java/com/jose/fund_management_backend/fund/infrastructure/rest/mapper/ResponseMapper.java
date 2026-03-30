package com.jose.fund_management_backend.fund.infrastructure.rest.mapper;

import com.jose.fund_management_backend.fund.domain.model.Fund;
import com.jose.fund_management_backend.fund.domain.model.Transaction;
import com.jose.fund_management_backend.fund.infrastructure.rest.dto.FundResponse;
import com.jose.fund_management_backend.fund.infrastructure.rest.dto.TransactionResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ResponseMapper {

    FundResponse toResponse(Fund fund);
    TransactionResponse toResponse(Transaction transaction);

}
