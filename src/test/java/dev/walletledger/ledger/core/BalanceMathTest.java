package dev.walletledger.ledger.core;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class BalanceMathTest {

    @Test
    void assetDebit_IncreaseBalance() {
        long result = BalanceMath.delta(AccountType.ASSET, Direction.D, 100);
        assertThat(result).isEqualTo(100);
    }

    @Test
    void assetCredit_DecreaseBalance() {
        long result = BalanceMath.delta(AccountType.ASSET, Direction.C, 100);
        assertThat(result).isEqualTo(-100);
    }

    @Test
    void nonAssetDebit_DecreaseBalance() {
        long result1 = BalanceMath.delta(AccountType.LIABILITY, Direction.D, 100);
        long result2 = BalanceMath.delta(AccountType.REVENUE, Direction.D, 100);
        assertThat(result1).isEqualTo(-100);
        assertThat(result2).isEqualTo(-100);
    }

    @Test
    void nonAssetCredit_IncreaseBalance() {
        long result1 = BalanceMath.delta(AccountType.LIABILITY, Direction.C, 100);
        long result2 = BalanceMath.delta(AccountType.REVENUE, Direction.C, 100);
        assertThat(result1).isEqualTo(100);
        assertThat(result2).isEqualTo(100);
    }
}
