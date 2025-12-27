package com.bank.multicurrencybanking.user.service;

import com.bank.multicurrencybanking.account.entity.Account;
import com.bank.multicurrencybanking.account.repository.AccountRepository;
import com.bank.multicurrencybanking.user.dto.request.SignUpRequest;
import com.bank.multicurrencybanking.user.dto.response.SignUpResponse;
import com.bank.multicurrencybanking.user.entity.User;
import com.bank.multicurrencybanking.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public SignUpResponse signUp(SignUpRequest signUpRequest) {
        String email = signUpRequest.email();
        String password = passwordEncoder.encode(signUpRequest.password());
        String name = signUpRequest.name();

        if (userRepository.existsByEmail(email)){
            throw new RuntimeException("이미 존재하는 회원입니다.");
        }

        User user = User.builder()
                .email(email)
                .password(password)
                .name(name)
                .build();
        userRepository.save(user);
        createDefaultAccounts(user);

        return SignUpResponse.builder()
                .email(email)
                .name(name)
                .build();
    }

    private void createDefaultAccounts(User user) {
        Account krwAccount = Account.builder()
                .user(user)
                .currencyCode("KRW")
                .balance(10000000)
                .build();

        Account usdAccount = Account.builder()
                .user(user)
                .currencyCode("USD")
                .balance(0)
                .build();

        accountRepository.saveAll(List.of(krwAccount, usdAccount));
    }

}
