package com.bank.multicurrencybanking.transaction.entity;

import com.bank.multicurrencybanking.account.entity.Account;
import com.bank.multicurrencybanking.common.BaseEntity;
import com.bank.multicurrencybanking.user.entity.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name="transactions")
@NoArgsConstructor
@AllArgsConstructor
public class Transaction extends BaseEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="transaction_id")
    long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "from_account_id")
    private Account fromAccount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "to_account_id")
    private Account toAccount;

    @Column(name="transaction_type")
    String transactionType;

    String status;

    @Column(name="from_currency")
    String fromCurrency;

    @Column(name="to_currency")
    String toCurrency;

    @Column(name="from_amount")
    int fromAmount;

    @Column(name="to_amount")
    int toAmount;

    @Builder
    public Transaction(User user, Account fromAccount, Account toAccount, String transactionType, String status, String fromCurrency, String toCurrency, int fromAmount, int toAmount) {
        this.user = user;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.transactionType = transactionType;
        this.status = status;
        this.fromCurrency = fromCurrency;
        this.toCurrency = toCurrency;
        this.fromAmount = fromAmount;
        this.toAmount = toAmount;
    }
}

