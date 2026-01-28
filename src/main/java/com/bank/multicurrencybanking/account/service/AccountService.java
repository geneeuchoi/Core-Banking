package com.bank.multicurrencybanking.account.service;

import com.bank.multicurrencybanking.account.dto.response.BalanceResponse;
import com.bank.multicurrencybanking.account.dto.response.CreateAccountResponse;
import com.bank.multicurrencybanking.account.entity.Account;
import com.bank.multicurrencybanking.account.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;


@Service
@RequiredArgsConstructor
public class AccountService {
    private static final float EXCHANGE_RATE = 0.00068F;
    private final AccountRepository accountRepository;

    @Transactional
    public CreateAccountResponse create(Long userId, String idempotencyKey) {
        String accountNumber = "1000-" + UUID.randomUUID().toString().substring(0, 8);

        Account account = Account.builder()
                .accountNumber(accountNumber)
                .userId(userId)
                .build();

        accountRepository.save(account);

        return CreateAccountResponse.builder()
                .id(account.getId())
                .userId(account.getUserId())
                .accountNumber(accountNumber)
                .balance(account.getBalance())
                .build();
    }

    @Transactional(readOnly=true)
    public BalanceResponse readBalance(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException(accountNumber));

        return BalanceResponse.builder()
                .balance(account.getBalance())
                .build();
    }


}
