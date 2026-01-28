package com.bank.multicurrencybanking.transaction.dto.request;

public record TransferRequest(
        Long userId,
        String accountNumber,
        Long amount
) {
}
