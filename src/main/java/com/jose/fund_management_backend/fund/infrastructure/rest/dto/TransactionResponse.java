package com.jose.fund_management_backend.fund.infrastructure.rest.dto;

import com.jose.fund_management_backend.fund.domain.model.TransactionType;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class TransactionResponse {

    private String id;
    private String userId;
    private String fundId;
    private TransactionType type;
    private BigDecimal amount;
    private LocalDateTime date;
}
