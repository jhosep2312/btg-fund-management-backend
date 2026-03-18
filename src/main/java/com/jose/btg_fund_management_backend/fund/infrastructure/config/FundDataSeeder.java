package com.jose.btg_fund_management_backend.fund.infrastructure.config;

import com.jose.btg_fund_management_backend.fund.domain.model.Fund;
import com.jose.btg_fund_management_backend.fund.domain.ports.out.FundRepositoryPort;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class FundDataSeeder {

    private final FundRepositoryPort fundRepositoryPort;

    @PostConstruct
    public void seedFunds() {
        List<Fund> existing = fundRepositoryPort.findAll();
        if (!existing.isEmpty()) {
            return;
        }

        List<Fund> funds = List.of(
                Fund.builder()
                        .id(UUID.randomUUID().toString())
                        .name("FPV_BTG_PACTUAL_RECAUDADORA")
                        .minimumAmount(new BigDecimal("75000"))
                        .category("FPV")
                        .build(),
                Fund.builder()
                        .id(UUID.randomUUID().toString())
                        .name("FPV_BTG_PACTUAL_ECOPETROL")
                        .minimumAmount(new BigDecimal("125000"))
                        .category("FPV")
                        .build(),
                Fund.builder()
                        .id(UUID.randomUUID().toString())
                        .name("DEUDAPRIVADA")
                        .minimumAmount(new BigDecimal("50000"))
                        .category("FIC")
                        .build(),
                Fund.builder()
                        .id(UUID.randomUUID().toString())
                        .name("FDO-ACCIONES")
                        .minimumAmount(new BigDecimal("250000"))
                        .category("FIC")
                        .build(),
                Fund.builder()
                        .id(UUID.randomUUID().toString())
                        .name("FPV_BTG_PACTUAL_DINAMICA")
                        .minimumAmount(new BigDecimal("100000"))
                        .category("FPV")
                        .build()
        );

        funds.forEach(fundRepositoryPort::save);
    }
}
