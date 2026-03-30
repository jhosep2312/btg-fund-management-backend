package com.jose.fund_management_backend.fund.infrastructure.repository;

import com.jose.fund_management_backend.fund.application.exceptions.TransactionPersistenceException;
import com.jose.fund_management_backend.fund.domain.model.Transaction;
import com.jose.fund_management_backend.fund.domain.model.TransactionType;
import com.jose.fund_management_backend.fund.application.ports.out.TransactionRepositoryPort;
import com.jose.fund_management_backend.fund.infrastructure.repository.dynamoDb.TransactionRepositoryDynamoDb;
import com.jose.fund_management_backend.fund.infrastructure.repository.mapper.TransactionMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static com.jose.fund_management_backend.fund.application.constants.MessagesConstants.PERSISTENCE_ERROR;

@Component
@RequiredArgsConstructor
public class TransactionRepository implements TransactionRepositoryPort {

    private final TransactionRepositoryDynamoDb transactionRepositoryDynamoDb;

    @Override
    public Transaction save(Transaction transaction) {
        try {
            if (transaction.getId() == null || transaction.getId().isEmpty()) {
                transaction.setId(UUID.randomUUID().toString());
            }
            transactionRepositoryDynamoDb.save(TransactionMapper.toEntity(transaction));
            return transaction;
        } catch (Exception e) {
            throw new TransactionPersistenceException(String.format(PERSISTENCE_ERROR, e.getMessage()));
        }
    }

    @Override
    public List<Transaction> findByUserId(String userId) {
        try {
            return transactionRepositoryDynamoDb.findByUserId(userId)
                    .stream()
                    .map(TransactionMapper::toDomain)
                    .toList();

        } catch (Exception e) {
            throw new TransactionPersistenceException(String.format(PERSISTENCE_ERROR, e.getMessage()));
        }
    }

    @Override
    public Optional<Transaction> findLastSubscription(String userId, String fundId) {
        try {
            return transactionRepositoryDynamoDb.findByUserId(userId)
                    .stream()
                    .map(TransactionMapper::toDomain)
                    .filter(t -> t.getFundId().equals(fundId) && t.getType() == TransactionType.SUBSCRIBE)
                    .max(Comparator.comparing(Transaction::getDate));
        } catch (Exception e) {
            throw new TransactionPersistenceException(String.format(PERSISTENCE_ERROR, e.getMessage()));
        }
    }

}
