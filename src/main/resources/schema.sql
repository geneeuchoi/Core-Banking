set foreign_key_checks = 0;

DROP TABLE IF EXISTS transactions;
DROP TABLE IF EXISTS accounts;
DROP TABLE IF EXISTS users;

set foreign_key_checks = 1;

CREATE TABLE users (
                       user_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       email VARCHAR(100) NOT NULL UNIQUE,
                       name VARCHAR(50) NOT NULL,
                       password VARCHAR(255) NOT NULL,
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE accounts (
                        account_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        user_id BIGINT NOT NULL,
                        currency_code VARCHAR(50) NOT NULL,
                        balance INT NOT NULL,
                        CONSTRAINT fk_accounts_users FOREIGN KEY (user_id) REFERENCES users(user_id)
);

CREATE TABLE transactions (
                        transaction_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        user_id BIGINT NOT NULL,
                        from_account_id BIGINT,
                        to_account_id BIGINT,
                        transaction_type VARCHAR(20) NOT NULL,
                        status VARCHAR(20) NOT NULL,
                        from_amount INT NOT NULL,
                        to_amount INT NOT NULL,
                        from_currency VARCHAR(20) NOT NULL,
                        to_currency VARCHAR(20) NOT NULL,
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                        updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                        CONSTRAINT fk_transaction_user FOREIGN KEY (user_id) REFERENCES users(user_id),
                        CONSTRAINT fk_transaction_from_account FOREIGN KEY (from_account_id) REFERENCES accounts(account_id),
                        CONSTRAINT fk_transaction_to_account FOREIGN KEY (to_account_id) REFERENCES accounts(account_id)
);