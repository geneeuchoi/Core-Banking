package com.bank.multicurrencybanking.account.service;

import com.bank.multicurrencybanking.account.dto.request.ExchangeRequest;
import com.bank.multicurrencybanking.account.dto.response.ExchangeResponse;
import com.bank.multicurrencybanking.account.entity.Account;
import com.bank.multicurrencybanking.account.repository.AccountRepository;
import com.bank.multicurrencybanking.transaction.entity.Transaction;
import com.bank.multicurrencybanking.transaction.repository.TransactionRepository;
import com.bank.multicurrencybanking.user.entity.User;
import com.bank.multicurrencybanking.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AccountService {
    private static final float EXCHANGE_RATE = 0.00068F;
    private final UserRepository userRepository;
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    @Transactional
    public ExchangeResponse exchange(long userId, ExchangeRequest exchangeRequest) {
        int amountUsd = exchangeRequest.dollars();

        Account krwAccount = accountRepository.findByUserIdAndCurrencyCode(userId, "KRW")
                .orElseThrow(() -> new RuntimeException("원화 계좌 없음"));

        Account usdAccount = accountRepository.findByUserIdAndCurrencyCode(userId, "USD")
                .orElseThrow(() -> new RuntimeException("달러 계좌 없음"));

        int requiredKrw = Math.round(amountUsd / EXCHANGE_RATE);

        if (krwAccount.getBalance() >= requiredKrw) {
            krwAccount.withdraw(requiredKrw);
            usdAccount.deposit(amountUsd);
        }

        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("고객 없음"));;
        Transaction transaction = Transaction.builder()
                .user(user)
                .fromAccount(krwAccount)
                .toAccount(usdAccount)
                .transactionType("EXCHANGE")
                .status("SUCCESS")
                .fromCurrency("KRW")
                .toCurrency("USD")
                .fromAmount(requiredKrw)
                .toAmount(amountUsd)
                .build();
        transactionRepository.save(transaction);

        return ExchangeResponse.builder()
                .userId(userId)
                .wonBalance(krwAccount.getBalance())
                .dollarBalance(usdAccount.getBalance())
                .build();
    }
}
