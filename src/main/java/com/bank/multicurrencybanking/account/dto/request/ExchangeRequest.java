package com.bank.multicurrencybanking.account.dto.request;

import jakarta.validation.constraints.NotEmpty;

public record ExchangeRequest(
        @NotEmpty(message = "환전할 금액은 필수입니다.")
        int dollars) {
}
