package com.bank.multicurrencybanking.transaction.service;

import com.bank.multicurrencybanking.account.entity.Account;
import com.bank.multicurrencybanking.account.repository.AccountRepository;
import com.bank.multicurrencybanking.transaction.dto.request.TransferRequest;
import com.bank.multicurrencybanking.transaction.dto.response.TransferResponse;
import com.bank.multicurrencybanking.transaction.dto.event.TransactionEvent;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionHistoryProducerService transactionHistoryProducerService;

    @Transactional
    public TransferResponse transfer(TransferRequest transferRequest) {
        Account senderAccount = accountRepository.findByUserIdWithLock(transferRequest.userId())
                .orElseThrow(() -> new RuntimeException("계좌가 존재하지 않습니다."));

        Account receiverAccount = accountRepository.findByAccountNumberWithLock(transferRequest.accountNumber())
                .orElseThrow(() -> new RuntimeException("계좌가 존재하지 않습니다."));

        if (senderAccount.getBalance() >= transferRequest.amount()) {
           senderAccount.send(transferRequest.amount());
           receiverAccount.receive(transferRequest.amount());

            transactionHistoryProducerService.sendTransferEvent(new TransactionEvent(
                    senderAccount.getUserId(),
                    receiverAccount.getUserId(),
                    transferRequest.amount(),
                    senderAccount.getBalance(),
                    receiverAccount.getBalance(),
                    "TRANSFER"
            ));
        }

        return TransferResponse.builder()
                .receiverBalance(receiverAccount.getBalance())
                .senderBalance(senderAccount.getBalance())
                .build();
    }
}
