package com.bank.multicurrencybanking.account.dto.response;

import lombok.Builder;

@Builder
public record CreateAccountResponse(Long id,
                                    Long userId,
                                    String accountNumber,
                                    Long balance) {
}
