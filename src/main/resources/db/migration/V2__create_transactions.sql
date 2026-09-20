CREATE TABLE transactions (
    id              BIGSERIAL PRIMARY KEY,
    transaction_ref UUID NOT NULL UNIQUE,
    txn_type        VARCHAR NOT NULL CHECK (txn_type IN ('TOPUP','TRANSFER','WITHDRAWAL','HOLD','RELEASE','CAPTURE','FEE')),
    status          VARCHAR NOT NULL DEFAULT 'POSTED',
    metadata        JSONB NOT NULL DEFAULT '{}',
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now()
);
