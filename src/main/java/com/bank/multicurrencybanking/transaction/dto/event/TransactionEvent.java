package com.bank.multicurrencybanking.transaction.dto.event;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class TransactionEvent {
    private Long senderUserId;
    private Long receiverUserId;
    private Long amount;
    private Long senderBalanceAfter;
    private Long receiverBalanceAfter;
    private String type;
}
