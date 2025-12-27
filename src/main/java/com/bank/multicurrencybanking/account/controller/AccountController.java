package com.bank.multicurrencybanking.account.controller;

import com.bank.multicurrencybanking.account.dto.request.ExchangeRequest;
import com.bank.multicurrencybanking.account.dto.response.ExchangeResponse;
import com.bank.multicurrencybanking.account.service.AccountService;
import com.bank.multicurrencybanking.security.service.CustomUserDetails;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/account")
@RequiredArgsConstructor
@Tag(name = "Account API", description = "Account Controller")
public class AccountController {
    private final AccountService accountService;

    @PostMapping("/exchange")
    @Operation(summary = "exchange to other currency", description = "다른 화폐로 환전")
    public ExchangeResponse exchange(@AuthenticationPrincipal CustomUserDetails customUserDetails, @Valid @RequestBody ExchangeRequest exchangeRequest){
        return accountService.exchange(customUserDetails.getUserId(), exchangeRequest);
    }




}
