package com.jose.btg_fund_management_backend.fund.domain.ports.in;

import com.jose.btg_fund_management_backend.fund.domain.model.Transaction;

import java.util.List;

public interface FundService {
    Transaction subscribeToFund(String userId, String fundId);
    Transaction unsubscribeFromFund(String userId, String fundId);
    List<Transaction> getTransactionHistory(String userId);
}
