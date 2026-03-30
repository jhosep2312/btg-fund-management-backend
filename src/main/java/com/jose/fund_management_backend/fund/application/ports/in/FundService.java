package com.jose.fund_management_backend.fund.application.ports.in;

import com.jose.fund_management_backend.fund.domain.model.Fund;
import com.jose.fund_management_backend.fund.domain.model.Transaction;

import java.util.List;

public interface FundService {

    List<Fund> findAllFunds();
    Transaction subscribeToFund(String userId, String fundId);
    Transaction unsubscribeFromFund(String userId, String fundId);
    List<Transaction> getTransactionHistory(String userId);
}
