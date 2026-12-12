package dev.walletledger.ledger.core;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class LedgerPostingEngine {

    private final JdbcTemplate jdbc;

    public LedgerPostingEngine(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }


    public Map<String, Long> resolveAccountIds(List<Posting> postings){
        Map<String, Long> ids = new HashMap<>();
        Set<String> keys = new HashSet<>();
        for (Posting p : postings) {
            keys.add(p.accountKey());
        }
        if(keys.size() == 0){
            throw new IllegalArgumentException("Postings do not have any keys");
        }
        String placeholder = "?,".repeat(keys.size());
        placeholder = placeholder.substring(0, placeholder.length() - 1);
        String sql = "SELECT * FROM ACCOUNTS WHERE account_key in (" + placeholder + ")";
        jdbc.query(sql, rs->{
            ids.put(rs.getString("account_key"), rs.getLong("id"));
        }, keys.toArray());
        if(ids.size() != keys.size()){
            throw new IllegalArgumentException("Unknown accounts");
        }
        
        return ids;
    }
}