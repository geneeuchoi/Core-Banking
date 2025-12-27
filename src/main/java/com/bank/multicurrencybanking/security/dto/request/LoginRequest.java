package com.bank.multicurrencybanking.security.dto.request;

public record LoginRequest(
        String username,
        String password
) {
}
