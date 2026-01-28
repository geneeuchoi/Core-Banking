package com.bank.multicurrencybanking.transaction.controller;

import com.bank.multicurrencybanking.transaction.dto.request.TransferRequest;
import com.bank.multicurrencybanking.transaction.dto.response.TransferResponse;
import com.bank.multicurrencybanking.transaction.service.TransactionService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/transaction")
@RequiredArgsConstructor
@Tag(name = "Transaction API", description = "Transaction Controller")
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping("/transfer")
    public TransferResponse transfer (@RequestBody TransferRequest transferRequest) {
        return transactionService.transfer(transferRequest);
    }
}
