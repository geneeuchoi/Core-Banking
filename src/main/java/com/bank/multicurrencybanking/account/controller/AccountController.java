package com.bank.multicurrencybanking.account.controller;

import com.bank.multicurrencybanking.account.dto.response.BalanceResponse;
import com.bank.multicurrencybanking.account.dto.response.CreateAccountResponse;
import com.bank.multicurrencybanking.account.service.AccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/account")
@RequiredArgsConstructor
@Tag(name = "Account API", description = "Account Controller")
public class AccountController {

    private final AccountService accountService;

    @PostMapping("")
    @Operation(summary = "open new account", description = "새로운 계좌 개설")
    public CreateAccountResponse create(@RequestBody Long userId, String idempotencyKey) {
        return accountService.create(userId, idempotencyKey);
    }

    @GetMapping("")
    @Operation(summary = "read account balance", description = "계좌 잔액 조회")
    public BalanceResponse readBalance(@RequestBody String accountNumber) {
        return accountService.readBalance(accountNumber);
    }

}
