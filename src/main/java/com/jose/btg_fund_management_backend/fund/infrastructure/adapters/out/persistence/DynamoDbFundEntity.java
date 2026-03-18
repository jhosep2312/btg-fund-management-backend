package com.jose.btg_fund_management_backend.fund.infrastructure.adapters.out.persistence;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@DynamoDbBean
public class DynamoDbFundEntity {

    private String id;
    private String name;
    private BigDecimal minimumAmount;
    private String category;

    @DynamoDbPartitionKey
    public String getId() {
        return id;
    }
}
