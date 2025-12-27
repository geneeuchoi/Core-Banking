package com.bank.multicurrencybanking.account.entity;

import com.bank.multicurrencybanking.user.entity.User;
import jakarta.persistence.*;
import lombok.*;


@Getter
@Entity
@Table(name = "accounts")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class Account {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="account_id")
    private Long id;
    @ManyToOne @JoinColumn(name="user_id")
    private User user;
    @Column(name="currency_code")
    private String currencyCode;
    private int balance;

    @Builder
    public Account(User user, String currencyCode, int balance) {
        this.user = user;
        this.currencyCode = currencyCode;
        this.balance = balance;
    }

    public int withdraw(int operandBalance) {
        this.balance = this.getBalance() - operandBalance;
        return this.balance;
    }
    public int deposit(int operandBalance) {
        this.balance = this.getBalance() + operandBalance;
        return this.balance;
    }
}
