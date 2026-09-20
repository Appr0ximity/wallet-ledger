CREATE TABLE accounts (
    id             BIGSERIAL NOT NULL PRIMARY KEY,
    account_key    VARCHAR NOT NULL UNIQUE,
    owner_id       BIGINT,
    account_type   VARCHAR CHECK (account_type IN ('LIABILITY','ASSET','REVENUE')) NOT NULL,
    currency       CHAR(3) NOT NULL,
    created_at     TIMESTAMPTZ NOT NULL DEFAULT now(),
    allow_negative BOOLEAN NOT NULL DEFAULT FALSE
);
