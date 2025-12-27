package com.bank.multicurrencybanking.transaction.service;

import com.bank.multicurrencybanking.security.service.CustomUserDetails;
import com.bank.multicurrencybanking.transaction.dto.response.TransactionListResponse;
import com.bank.multicurrencybanking.transaction.dto.response.TransactionResponse;
import com.bank.multicurrencybanking.transaction.entity.Transaction;
import com.bank.multicurrencybanking.transaction.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {
    private final TransactionRepository transactionRepository;

    public TransactionListResponse get(long userId) {
        List<Transaction> transactionList = transactionRepository.findByUserId(userId);

        List<TransactionResponse> responses = transactionList.stream()
                .map(TransactionResponse::new)
                .toList();

        return new TransactionListResponse(responses, responses.size());

    }
}
