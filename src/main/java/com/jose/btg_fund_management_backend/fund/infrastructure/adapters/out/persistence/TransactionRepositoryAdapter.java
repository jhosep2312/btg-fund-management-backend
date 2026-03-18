package com.jose.btg_fund_management_backend.fund.infrastructure.adapters.out.persistence;

import com.jose.btg_fund_management_backend.fund.domain.model.Transaction;
import com.jose.btg_fund_management_backend.fund.domain.model.TransactionType;
import com.jose.btg_fund_management_backend.fund.domain.ports.out.TransactionRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class TransactionRepositoryAdapter implements TransactionRepositoryPort {

    private final DynamoDbTransactionRepository dynamoDbTransactionRepository;

    @Override
    public Transaction save(Transaction transaction) {
        if (transaction.getId() == null || transaction.getId().isEmpty()) {
            transaction.setId(UUID.randomUUID().toString());
        }
        DynamoDbTransactionEntity entity = toEntity(transaction);
        dynamoDbTransactionRepository.save(entity);
        return toDomain(entity);
    }

    @Override
    public List<Transaction> findByUserId(String userId) {
        return dynamoDbTransactionRepository.findByUserId(userId)
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public Optional<Transaction> findLastSubscription(String userId, String fundId) {
        return dynamoDbTransactionRepository.findByUserId(userId)
                .stream()
                .map(this::toDomain)
                .filter(t -> t.getFundId().equals(fundId) && t.getType() == TransactionType.SUBSCRIBE)
                .max(Comparator.comparing(Transaction::getDate));
    }

    private Transaction toDomain(DynamoDbTransactionEntity entity) {
        return Transaction.builder()
                .id(entity.getId())
                .userId(entity.getUserId())
                .fundId(entity.getFundId())
                .type(TransactionType.valueOf(entity.getType()))
                .amount(entity.getAmount())
                .date(LocalDateTime.parse(entity.getDate()))
                .build();
    }

    private DynamoDbTransactionEntity toEntity(Transaction transaction) {
        return DynamoDbTransactionEntity.builder()
                .id(transaction.getId())
                .userId(transaction.getUserId())
                .fundId(transaction.getFundId())
                .type(transaction.getType().name())
                .amount(transaction.getAmount())
                .date(transaction.getDate().toString())
                .build();
    }
}
