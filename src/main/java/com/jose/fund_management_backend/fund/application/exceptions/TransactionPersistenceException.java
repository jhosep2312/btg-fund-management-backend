package com.jose.fund_management_backend.fund.application.exceptions;

public class TransactionPersistenceException extends RuntimeException {
    public TransactionPersistenceException(String message) {
        super(message);
    }

}
