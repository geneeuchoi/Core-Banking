package com.bank.multicurrencybanking.user.entity;

import com.bank.multicurrencybanking.account.entity.Account;
import com.bank.multicurrencybanking.common.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Entity
@Table(name = "users")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class User extends BaseEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="user_id")
    private Long id;
    @OneToMany(mappedBy = "user")
    private List<Account> account;
    private String email;
    private String password;
    private String name;

    @Builder
    public User(String email, String password, String name) {
        this.email = email;
        this.password = password;
        this.name = name;
    }
}
