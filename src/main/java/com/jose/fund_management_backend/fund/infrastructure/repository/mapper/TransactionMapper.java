package com.jose.fund_management_backend.fund.infrastructure.repository.mapper;

import com.jose.fund_management_backend.fund.domain.model.Transaction;
import com.jose.fund_management_backend.fund.domain.model.TransactionType;
import com.jose.fund_management_backend.fund.infrastructure.repository.dynamoDb.entity.TransactionEntityDynamoDb;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TransactionMapper {

    public static TransactionEntityDynamoDb toEntity(Transaction domain) {
        if ( domain == null ) {
            return null;
        }

        TransactionEntityDynamoDb.TransactionEntityDynamoDbBuilder transactionEntityDynamoDb = TransactionEntityDynamoDb.builder();

        transactionEntityDynamoDb.id( domain.getId() );
        transactionEntityDynamoDb.userId( domain.getUserId() );
        transactionEntityDynamoDb.fundId( domain.getFundId() );
        if ( domain.getType() != null ) {
            transactionEntityDynamoDb.type( domain.getType().name() );
        }
        transactionEntityDynamoDb.amount( domain.getAmount() );
        if ( domain.getDate() != null ) {
            transactionEntityDynamoDb.date( DateTimeFormatter.ISO_LOCAL_DATE_TIME.format( domain.getDate() ) );
        }

        return transactionEntityDynamoDb.build();
    }

    public static Transaction toDomain(TransactionEntityDynamoDb entity) {
        if ( entity == null ) {
            return null;
        }

        Transaction.TransactionBuilder transaction = Transaction.builder();

        transaction.id( entity.getId() );
        transaction.userId( entity.getUserId() );
        transaction.fundId( entity.getFundId() );
        if ( entity.getType() != null ) {
            transaction.type( Enum.valueOf( TransactionType.class, entity.getType() ) );
        }
        transaction.amount( entity.getAmount() );
        if ( entity.getDate() != null ) {
            transaction.date( LocalDateTime.parse( entity.getDate() ) );
        }

        return transaction.build();
    }
}
