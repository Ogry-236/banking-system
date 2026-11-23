CREATE DATABASE IF NOT EXISTS bac_banking;
USE bac_banking;

CREATE TABLE IF NOT EXISTS customers (
  customer_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  first_name VARCHAR(60) NOT NULL,
  surname VARCHAR(60) NOT NULL,
  address VARCHAR(255) NOT NULL,
  contact_information VARCHAR(100) NOT NULL,
  employed BOOLEAN NOT NULL DEFAULT FALSE,
  employer_name VARCHAR(120),
  employer_address VARCHAR(255),
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CHECK ((employed = TRUE) OR (employer_name IS NULL AND employer_address IS NULL))
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS users (
  user_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  customer_id BIGINT NULL UNIQUE,
  username VARCHAR(60) NOT NULL UNIQUE,
  password_hash VARCHAR(255) NOT NULL,
  role ENUM('CUSTOMER','ADMIN') NOT NULL DEFAULT 'CUSTOMER',
  active BOOLEAN NOT NULL DEFAULT TRUE,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_user_customer FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS accounts (
  account_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  account_number VARCHAR(24) NOT NULL UNIQUE,
  customer_id BIGINT NOT NULL,
  account_type ENUM('SAVINGS','INVESTMENT','CHEQUE') NOT NULL,
  balance DECIMAL(15,2) NOT NULL DEFAULT 0.00,
  branch VARCHAR(80) NOT NULL DEFAULT 'Gaborone',
  opened_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  active BOOLEAN NOT NULL DEFAULT TRUE,
  CONSTRAINT fk_account_customer FOREIGN KEY (customer_id) REFERENCES customers(customer_id),
  CHECK (balance >= 0)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS transactions (
  transaction_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  account_id BIGINT NOT NULL,
  transaction_type ENUM('DEPOSIT','WITHDRAWAL','INTEREST') NOT NULL,
  amount DECIMAL(15,2) NOT NULL,
  transaction_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  description VARCHAR(255),
  balance_after DECIMAL(15,2) NOT NULL,
  CONSTRAINT fk_transaction_account FOREIGN KEY (account_id) REFERENCES accounts(account_id),
  CHECK (amount > 0),
  INDEX idx_transaction_account_date (account_id, transaction_date)
) ENGINE=InnoDB;
