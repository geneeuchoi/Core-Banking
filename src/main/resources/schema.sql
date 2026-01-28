
DROP TABLE IF EXISTS accounts;
DROP TABLE IF EXISTS transaction_histories;

CREATE TABLE accounts (
                        account_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        user_id BIGINT NOT NULL,
                        account_number VARCHAR(50) NOT NULL,
                        balance BIGINT NOT NULL
);


CREATE TABLE transaction_histories (
                        transaction_history_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        sender_user_id BIGINT NOT NULL,
                        receiver_user_id BIGINT NOT NULL,
                        amount BIGINT,
                        sender_balance_after BIGINT,
                        receiver_balance_after BIGINT,
                        type VARCHAR(50) NOT NULL
);