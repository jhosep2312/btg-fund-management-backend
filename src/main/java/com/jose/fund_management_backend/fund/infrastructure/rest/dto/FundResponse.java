package com.jose.fund_management_backend.fund.infrastructure.rest.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class FundResponse {

    private String id;
    private String name;
    private BigDecimal minimumAmount;
    private String category;
}
