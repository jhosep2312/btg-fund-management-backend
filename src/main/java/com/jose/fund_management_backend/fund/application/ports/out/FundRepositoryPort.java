package com.jose.fund_management_backend.fund.application.ports.out;

import com.jose.fund_management_backend.fund.domain.model.Fund;

import java.util.List;
import java.util.Optional;

public interface FundRepositoryPort {
    Optional<Fund> findById(String id);
    List<Fund> findAll();
    Fund save(Fund fund);
}
