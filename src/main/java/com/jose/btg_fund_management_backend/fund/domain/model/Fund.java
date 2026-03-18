package com.jose.btg_fund_management_backend.fund.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Fund {
    private String id;
    private String name;
    private BigDecimal minimumAmount;
    private String category;
}
