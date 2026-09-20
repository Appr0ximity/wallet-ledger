CREATE TABLE account_balance (
    account_id      BIGINT PRIMARY KEY REFERENCES accounts(id),
    balance_minor   BIGINT NOT NULL DEFAULT 0,
    version         BIGINT NOT NULL DEFAULT 0,
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT now()
);
