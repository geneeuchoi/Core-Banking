package com.bank.multicurrencybanking.account.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExchangeResponse {
    private long userId;
    private int wonBalance;
    private int dollarBalance;
}
