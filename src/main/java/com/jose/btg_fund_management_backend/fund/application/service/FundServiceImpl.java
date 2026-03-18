package com.jose.btg_fund_management_backend.fund.application.service;

import com.jose.btg_fund_management_backend.auth.domain.model.User;
import com.jose.btg_fund_management_backend.auth.domain.ports.out.UserRepositoryPort;
import com.jose.btg_fund_management_backend.fund.domain.model.Fund;
import com.jose.btg_fund_management_backend.fund.domain.model.Transaction;
import com.jose.btg_fund_management_backend.fund.domain.model.TransactionType;
import com.jose.btg_fund_management_backend.fund.domain.ports.in.FundService;
import com.jose.btg_fund_management_backend.fund.domain.ports.out.FundRepositoryPort;
import com.jose.btg_fund_management_backend.fund.domain.ports.out.TransactionRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FundServiceImpl implements FundService {

    private final FundRepositoryPort fundRepositoryPort;
    private final TransactionRepositoryPort transactionRepositoryPort;
    private final UserRepositoryPort userRepositoryPort;

    @Override
    public Transaction subscribeToFund(String userId, String fundId) {
        Fund fund = fundRepositoryPort.findById(fundId)
                .orElseThrow(() -> new RuntimeException("Fondo no encontrado: " + fundId));

        User user = userRepositoryPort.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + userId));

        if (user.getBalance().compareTo(fund.getMinimumAmount()) < 0) {
            throw new IllegalStateException(
                    "No tiene saldo disponible para vincularse al fondo " + fund.getName());
        }

        user.setBalance(user.getBalance().subtract(fund.getMinimumAmount()));
        userRepositoryPort.save(user);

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
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + userId));

        Transaction lastSubscription = transactionRepositoryPort.findLastSubscription(userId, fundId)
                .orElseThrow(() -> new RuntimeException(
                        "No se encontró una suscripción activa al fondo: " + fundId));


        user.setBalance(user.getBalance().add(lastSubscription.getAmount()));
        userRepositoryPort.save(user);
//Para esto se puede usar aop para no ensuciar el codigo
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
