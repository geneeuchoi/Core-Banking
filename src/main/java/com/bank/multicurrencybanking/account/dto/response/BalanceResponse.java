package com.bank.multicurrencybanking.account.dto.response;

import lombok.Builder;

@Builder
public record BalanceResponse(Long balance) {
}
