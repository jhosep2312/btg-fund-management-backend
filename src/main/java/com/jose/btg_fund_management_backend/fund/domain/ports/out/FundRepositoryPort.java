package com.jose.btg_fund_management_backend.fund.domain.ports.out;

import com.jose.btg_fund_management_backend.fund.domain.model.Fund;

import java.util.List;
import java.util.Optional;

public interface FundRepositoryPort {
    Optional<Fund> findById(String id);
    List<Fund> findAll();
    Fund save(Fund fund);
}
