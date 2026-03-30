package com.jose.fund_management_backend.fund.application.ports.out;

import com.jose.fund_management_backend.fund.domain.model.Transaction;

import java.util.List;
import java.util.Optional;

public interface TransactionRepositoryPort {
    Transaction save(Transaction transaction);
    List<Transaction> findByUserId(String userId);
    Optional<Transaction> findLastSubscription(String userId, String fundId);
}
