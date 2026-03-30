package com.jose.fund_management_backend.fund.application.service;

import com.jose.fund_management_backend.auth.domain.model.User;
import com.jose.fund_management_backend.auth.domain.ports.out.UserRepositoryPort;
import com.jose.fund_management_backend.fund.application.exceptions.InsufficientBalanceException;
import com.jose.fund_management_backend.fund.application.exceptions.ResourceNotFoundException;
import com.jose.fund_management_backend.fund.domain.model.Fund;
import com.jose.fund_management_backend.fund.domain.model.Transaction;
import com.jose.fund_management_backend.fund.domain.model.TransactionType;
import com.jose.fund_management_backend.fund.application.ports.in.FundService;
import com.jose.fund_management_backend.fund.application.ports.out.FundRepositoryPort;
import com.jose.fund_management_backend.fund.application.ports.out.TransactionRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

import static com.jose.fund_management_backend.fund.application.constants.MessagesConstants.*;

@Service
@RequiredArgsConstructor
public class FundServiceImpl implements FundService {

    private final FundRepositoryPort fundRepositoryPort;
    private final TransactionRepositoryPort transactionRepositoryPort;
    private final UserRepositoryPort userRepositoryPort;

    @Override
    public List<Fund> findAllFunds() {
        return fundRepositoryPort.findAll();
    }

    @Override
    public Transaction subscribeToFund(String userId, String fundId) {
        Fund fund = fundRepositoryPort.findById(fundId)
                .orElseThrow(() -> new ResourceNotFoundException(String.format(FUND_NOT_FOUND, fundId)));

        User user = userRepositoryPort.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(String.format(USER_NOT_FOUND, userId)));

        if (user.getBalance().compareTo(fund.getMinimumAmount()) < 0) {

            throw new InsufficientBalanceException(String.format(INSUFFICIENT_BALANCE, fund.getName()));
        }

        user.subtractBalance(fund.getMinimumAmount());
        userRepositoryPort.save(user);

        //Para esto se puede usar aop para no ensuciar el codigo
        Transaction transaction = Transaction.builder()
                .id(UUID.randomUUID().toString())
                .userId(userId)
                .fundId(fundId)
                .type(TransactionType.SUBSCRIBE)
                .amount(fund.getMinimumAmount())
                .date(LocalDateTime.now())
                .build();


        return transactionRepositoryPort.save(transaction);
    }

    @Override
    public Transaction unsubscribeFromFund(String userId, String fundId) {
        User user = userRepositoryPort.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(String.format(USER_NOT_FOUND, userId)));

        Transaction lastSubscription = transactionRepositoryPort.findLastSubscription(userId, fundId)
                .orElseThrow(() -> new ResourceNotFoundException(String.format(SUBSCRIPTION_NOT_FOUND, fundId)));


        user.setBalance(user.getBalance().add(lastSubscription.getAmount()));
        userRepositoryPort.save(user);

        Transaction transaction = Transaction.builder()
                .id(UUID.randomUUID().toString())
                .userId(userId)
                .fundId(fundId)
                .type(TransactionType.UNSUBSCRIBE)
                .amount(lastSubscription.getAmount())
                .date(LocalDateTime.now())
                .build();

        return transactionRepositoryPort.save(transaction);
    }

    @Override
    public List<Transaction> getTransactionHistory(String userId) {
        return transactionRepositoryPort.findByUserId(userId)
                .stream()
                .sorted(Comparator.comparing(Transaction::getDate).reversed())
                .toList();
    }


}
