package com.bank.multicurrencybanking.account.repository;

import com.bank.multicurrencybanking.account.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByUserIdAndCurrencyCode(long userId, String krw);
}
