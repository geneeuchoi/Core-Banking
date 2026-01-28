package com.bank.multicurrencybanking.account.entity;

import jakarta.persistence.*;
import lombok.*;


@Getter
@Entity
@Table(name = "accounts", indexes = {
        @Index(name = "idx_account_user_id", columnList = "user_id", unique = true),
        @Index(name = "idx_account_number", columnList = "account_number", unique = true)
})
@NoArgsConstructor
@AllArgsConstructor
public class Account {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="account_id")
    private Long id;

    @Column(name="user_id", unique=true)
    private Long userId;

    @Column(name="account_number", unique = true, nullable = false)
    private String accountNumber;

    private Long balance;

    @Builder
    public Account(Long userId, String accountNumber) {
        this.userId = userId;
        this.accountNumber = accountNumber;
        this.balance = 1000000L;
    }

    public void send(Long amount) {
        this.balance = this.balance - amount;
    }

    public void receive(Long amount) {
        this.balance = this.balance + amount;
    }

//    public int withdraw(int operandBalance) {
//        this.balance = this.getBalance() - operandBalance;
//        return this.balance;
//    }
//    public int deposit(int operandBalance) {
//        this.balance = this.getBalance() + operandBalance;
//        return this.balance;
//    }
}
