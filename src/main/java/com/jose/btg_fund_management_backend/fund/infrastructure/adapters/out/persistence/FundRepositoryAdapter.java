package com.jose.btg_fund_management_backend.fund.infrastructure.adapters.out.persistence;

import com.jose.btg_fund_management_backend.fund.domain.model.Fund;
import com.jose.btg_fund_management_backend.fund.domain.ports.out.FundRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class FundRepositoryAdapter implements FundRepositoryPort {

    private final DynamoDbFundRepository dynamoDbFundRepository;

    @Override
    public Optional<Fund> findById(String id) {
        return dynamoDbFundRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<Fund> findAll() {
        return dynamoDbFundRepository.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public Fund save(Fund fund) {
        DynamoDbFundEntity entity = toEntity(fund);
        dynamoDbFundRepository.save(entity);
        return toDomain(entity);
    }

    private Fund toDomain(DynamoDbFundEntity entity) {
        return Fund.builder()
                .id(entity.getId())
                .name(entity.getName())
                .minimumAmount(entity.getMinimumAmount())
                .category(entity.getCategory())
                .build();
    }

    private DynamoDbFundEntity toEntity(Fund fund) {
        return DynamoDbFundEntity.builder()
                .id(fund.getId())
                .name(fund.getName())
                .minimumAmount(fund.getMinimumAmount())
                .category(fund.getCategory())
                .build();
    }
}
