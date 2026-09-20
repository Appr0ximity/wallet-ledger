package dev.walletledger.ledger.core;

public final class BalanceMath {

    public static long delta(AccountType accountType, Direction direction, long amountMinor) {
        boolean isAsset = accountType == AccountType.ASSET;
        boolean isDebit = direction == Direction.D;

        if (isAsset) {
            return isDebit ? amountMinor : -amountMinor;
        } else {
            return isDebit ? -amountMinor : amountMinor;
        }
    }
}
