package com.bank.multicurrencybanking.transaction.dto.response;

import lombok.Builder;

@Builder
public record TransferResponse(
        Long senderBalance,
        Long receiverBalance
) {
}
