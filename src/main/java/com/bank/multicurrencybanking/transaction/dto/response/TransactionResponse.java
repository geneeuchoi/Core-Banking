package com.bank.multicurrencybanking.transaction.dto.response;

import com.bank.multicurrencybanking.transaction.entity.Transaction;

public record TransactionResponse(
        long transactionId,
        long userId,
        long fromAccountId,
        long toAccountId,
        int fromAmount,
        int toAmount,
        String fromCurrency,
        String toCurrency) {

    public TransactionResponse(Transaction transaction) {
        this(
                transaction.getId(),
                transaction.getUser().getId(),
                transaction.getFromAccount().getId(),
                transaction.getToAccount().getId(),
                transaction.getFromAmount(),
                transaction.getToAmount(),
                transaction.getFromCurrency(),
                transaction.getToCurrency()
        );
    }
}
