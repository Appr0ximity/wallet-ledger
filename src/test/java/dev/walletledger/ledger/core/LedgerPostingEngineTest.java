package dev.walletledger.ledger.core;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;

import dev.walletledger.TestcontainersConfiguration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@SpringBootTest 
@Import (TestcontainersConfiguration.class)
public class LedgerPostingEngineTest {
    @Autowired LedgerPostingEngine engine;
    @Autowired JdbcTemplate jdbc;

    @Test
    void resolveAccountIds_emptyPostings_throws() {
        LedgerPostingEngine engine = new LedgerPostingEngine(null);
        List<Posting> postings = new ArrayList<>();

        assertThatThrownBy(() -> engine.resolveAccountIds(postings))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Postings do not have any keys");
    }

    @Test
    void resolveAccountIds_unequalPostings_throws(){
        LedgerPostingEngine engine = new LedgerPostingEngine(jdbc);
        List<Posting> postings = new ArrayList<>();
        addAccount("abc");
        postings.add(new Posting("abc", Direction.C, 1230));
        postings.add(new Posting("abcd", Direction.D, 12399999));
        postings.add(new Posting("xyz", Direction.C, 123344));
        
        assertThatThrownBy(()-> engine.resolveAccountIds(postings))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Unknown accounts");
    }

    @Test
    void resolveAccountIds_equalPostings_asserts(){
        LedgerPostingEngine engine = new LedgerPostingEngine(jdbc);
        List<Posting> postings = new ArrayList<>();
        addAccount("abc");
        addAccount("abcd");
        addAccount("xyz");
        postings.add(new Posting("abc", Direction.C, 1230));
        postings.add(new Posting("abcd", Direction.D, 12399999));
        postings.add(new Posting("xyz", Direction.C, 123344));
        
        Map<String, Long> ids = engine.resolveAccountIds(postings);
        assertThat(ids).hasSize(3);
        assertThat(ids).containsKeys("abc", "abcd", "xyz");

    }

    @BeforeEach
    void cleanUp() {
        jdbc.update("DELETE FROM accounts");
    }

    void addAccount(String accountKey){
        jdbc.update("INSERT INTO accounts (account_key, account_type, currency, allow_negative) VALUES (?, ?, ?, ?)",
            accountKey, "LIABILITY", "INR", true);
    }
}
