package com.bank.multicurrencybanking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class MultiCurrencyBankingApplication {

    public static void main(String[] args) {
        SpringApplication.run(MultiCurrencyBankingApplication.class, args);
    }

}
