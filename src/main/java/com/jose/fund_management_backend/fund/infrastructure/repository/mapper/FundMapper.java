package com.jose.fund_management_backend.fund.infrastructure.repository.mapper;

import com.jose.fund_management_backend.fund.domain.model.Fund;
import com.jose.fund_management_backend.fund.infrastructure.repository.dynamoDb.entity.FundEntityDynamoDb;

public class FundMapper {

    public static FundEntityDynamoDb toEntity(Fund domain) {
        if (domain == null) {
            return null;
        }

        FundEntityDynamoDb.FundEntityDynamoDbBuilder fundEntityDynamoDb = FundEntityDynamoDb.builder();

        fundEntityDynamoDb.id(domain.getId());
        fundEntityDynamoDb.name(domain.getName());
        fundEntityDynamoDb.minimumAmount(domain.getMinimumAmount());
        fundEntityDynamoDb.category(domain.getCategory());

        return fundEntityDynamoDb.build();
    }

    public static Fund toDomain(FundEntityDynamoDb entity) {
        if (entity == null) {
            return null;
        }

        Fund.FundBuilder fund = Fund.builder();

        fund.id(entity.getId());
        fund.name(entity.getName());
        fund.minimumAmount(entity.getMinimumAmount());
        fund.category(entity.getCategory());

        return fund.build();
    }

}
