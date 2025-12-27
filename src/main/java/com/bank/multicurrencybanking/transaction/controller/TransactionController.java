package com.bank.multicurrencybanking.transaction.controller;

import com.bank.multicurrencybanking.security.service.CustomUserDetails;
import com.bank.multicurrencybanking.transaction.dto.response.TransactionListResponse;
import com.bank.multicurrencybanking.transaction.service.TransactionService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/transaction")
@RequiredArgsConstructor
@Tag(name = "Transaction API", description = "Transaction Controller")
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping
    public TransactionListResponse get(@AuthenticationPrincipal CustomUserDetails customUserDetails) {
        return transactionService.get(customUserDetails.getUserId());

    }
}
