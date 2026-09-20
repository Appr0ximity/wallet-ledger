package dev.walletledger.ledger.core;

public record Posting(String accountKey, Direction direction, long amountMinor) {}
