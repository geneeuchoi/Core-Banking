package com.bank.multicurrencybanking.transaction;

import com.bank.multicurrencybanking.account.entity.Account;
import com.bank.multicurrencybanking.account.repository.AccountRepository;
import com.bank.multicurrencybanking.transaction.dto.request.TransferRequest;
import com.bank.multicurrencybanking.transaction.service.TransactionService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.concurrent.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class TransferIntegrationTest {

    @Autowired private TransactionService transactionService;
    @Autowired private AccountRepository accountRepository;

    @Test
    void 동시성_테스트() throws InterruptedException {
        accountRepository.save(Account.builder()
                            .userId(1L)
                            .accountNumber("1000-1111")
                            .build());

        accountRepository.save(Account.builder()
                .userId(2L)
                .accountNumber("1000-2222")
                .build());

        int threadCount = 10000;
        ExecutorService executorService = Executors.newFixedThreadPool(32);
        CountDownLatch latch = new CountDownLatch(threadCount);
        for (int i = 0; i < threadCount; i++) {
            executorService.execute(() -> {
                try {
                    TransferRequest request = new TransferRequest(1L, "1000-2222", 100L);
                    transactionService.transfer(request);
                } catch (Exception e) {
                    System.out.println("에러 발생: " + e.getMessage());
                } finally {
                    latch.countDown();
                }
            });
        }


        latch.await();
        Account sender = accountRepository.findByUserId(1L).get();
        long expectedBalance = 0L;
        long actualBalance = sender.getBalance();

        assertEquals(expectedBalance, actualBalance,
                String.format("[동시성 이슈 발생] 기대 잔액: %d, 실제 잔액: %d", expectedBalance, actualBalance));

    }

    @Test
    void 읽기_테스트() throws InterruptedException  {
        accountRepository.save(Account.builder()
                .userId(1L)
                .accountNumber("1000-1111")
                .build());

        accountRepository.save(Account.builder()
                .userId(2L)
                .accountNumber("1000-2222")
                .build());

        ExecutorService executorService = Executors.newFixedThreadPool(2);
        CountDownLatch latch = new CountDownLatch(2);

        executorService.execute(()-> {
            transactionService.transfer(new TransferRequest(1L, "1000-2222", 1000L));
            latch.countDown();
        });

        executorService.execute(()-> {
            transactionService.transfer(new TransferRequest(2L, "1000-1111", 1000L));
            latch.countDown();
        });

        latch.await();

    }

    @Test
    @Timeout(value = 60, unit = TimeUnit.SECONDS)
    void 데드락_테스트() throws InterruptedException  {
//        accountRepository.save(Account.builder()
//                .userId(1L)
//                .accountNumber("1000-1111")
//                .build());
//
//        accountRepository.save(Account.builder()
//                .userId(2L)
//                .accountNumber("1000-2222")
//                .build());

        ExecutorService executorService = Executors.newFixedThreadPool(8);
        CountDownLatch latch = new CountDownLatch(10000);

        executorService.execute(()-> {
            transactionService.transfer(new TransferRequest(1L, "1000-f3760761", 100L));
            latch.countDown();
        });

        executorService.execute(()-> {
            transactionService.transfer(new TransferRequest(2L, "1000-0487f416", 100L));
            latch.countDown();
        });

        latch.await();

    }
}
