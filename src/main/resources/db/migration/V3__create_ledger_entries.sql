CREATE TABLE ledger_entries (
    id             BIGSERIAL PRIMARY KEY NOT NULL,
    transaction_id BIGINT NOT NULL REFERENCES transactions(id),
    account_id     BIGINT NOT NULL REFERENCES accounts(id),
    direction      CHAR(1) NOT NULL CHECK (direction IN ('D','C')),
    amount_minor   BIGINT NOT NULL CHECK (amount_minor > 0),
    currency       CHAR(3) NOT NULL,
    created_at     TIMESTAMPTZ NOT NULL DEFAULT now()
);
