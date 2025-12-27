package com.bank.multicurrencybanking.transaction.dto.response;

import java.util.List;

public record TransactionListResponse(
        List<TransactionResponse> transactions,
        int count
) {
}
