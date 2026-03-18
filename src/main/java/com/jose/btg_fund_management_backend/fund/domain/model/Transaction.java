package com.jose.btg_fund_management_backend.fund.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
    private String id;
    private String userId;
    private String fundId;
    private TransactionType type;
    private BigDecimal amount;
    private LocalDateTime date;
}
