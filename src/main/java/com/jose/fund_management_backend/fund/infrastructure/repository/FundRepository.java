package com.jose.fund_management_backend.fund.infrastructure.repository;

import com.jose.fund_management_backend.fund.application.exceptions.TransactionPersistenceException;
import com.jose.fund_management_backend.fund.domain.model.Fund;
import com.jose.fund_management_backend.fund.application.ports.out.FundRepositoryPort;
import com.jose.fund_management_backend.fund.infrastructure.repository.dynamoDb.FundRepositoryDynamoDb;
import com.jose.fund_management_backend.fund.infrastructure.repository.mapper.FundMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

import static com.jose.fund_management_backend.fund.application.constants.MessagesConstants.PERSISTENCE_ERROR;

@Component
@RequiredArgsConstructor
public class FundRepository implements FundRepositoryPort {

    private final FundRepositoryDynamoDb fundRepositoryDynamoDb;

    @Override
    public Optional<Fund> findById(String id) {
        try {
            return fundRepositoryDynamoDb.findById(id).map(FundMapper::toDomain);
        } catch (Exception e) {
            throw new TransactionPersistenceException(String.format(PERSISTENCE_ERROR, e.getMessage()));
        }
    }

    @Override
    public List<Fund> findAll() {
        try {
            return fundRepositoryDynamoDb.findAll().stream().map(FundMapper::toDomain).toList();
        } catch (Exception e) {
            throw new TransactionPersistenceException(String.format(PERSISTENCE_ERROR, e.getMessage()));
        }
    }

    @Override
    public Fund save(Fund fund) {
        try {
            fundRepositoryDynamoDb.save(FundMapper.toEntity(fund));
            return fund;
        } catch (Exception e) {
            throw new TransactionPersistenceException(String.format(PERSISTENCE_ERROR, e.getMessage()));
        }
    }
}
