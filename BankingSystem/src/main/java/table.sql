CREATE TABLE User
(
    id         SERIAL PRIMARY KEY,
    first_name VARCHAR,
    last_name  VARCHAR,
    age        INTEGER,
    username   VARCHAR,
    password   VARCHAR
);

CREATE TABLE Bank
(
    id            SERIAL PRIMARY KEY,
    bank_name     VARCHAR,
    branch_number VARCHAR
);

CREATE TABLE bankAccount
(
    id             SERIAL PRIMARY KEY,
    account_number VARCHAR,
    balance        DOUBLE PRECISION,
    user_id        INTEGER foreign key id REFERENCES User (id),
    bank_id        INTEGER foreign key REFERENCES Bank (id),
    creation_date  DATE
);

CREATE TABLE Card
(
    id            SERIAL PRIMARY KEY,
    card_number   VARCHAR,
    creation_date DATE,
    expire_date   DATE,
    bank_account  INTEGER REFERENCES BankAccount (id)
);

CREATE TABLE Transaction
(
    id                        SERIAL PRIMARY KEY,
    amount                    DOUBLE PRECISION,
    transaction_date          DATE,
    sender_bank_account_id    INTEGER,
    recipient_bank_account_id INTEGER,
    transaction_status        status
);


