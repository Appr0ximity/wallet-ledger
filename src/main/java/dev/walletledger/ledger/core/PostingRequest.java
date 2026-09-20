package dev.walletledger.ledger.core;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public record PostingRequest(
        UUID transactionRef,
        TxnType type,
        List<Posting> postings,
        Map<String, Object> metadata) {}
