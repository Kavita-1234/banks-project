package com.example.banks.Transaction.Repository;

import com.example.banks.Transaction.DTO.TotalDepositDTO;
import com.example.banks.Transaction.DTO.TransAmountDTO;
import com.example.banks.Transaction.DTO.TransDTO;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TransJDBC {
    private final JdbcTemplate jdbcTemplate;

    public TransJDBC(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<TransDTO> calculateAvgrageTransactionPerAccount(){
        String sql = "SELECT avg(t.amount) as Average_Transaction_Amount, a.account_type as Account_type\n" +
                "from transactions t \n" +
                "join accounts a on a.account_id = t.account_id\n" +
                "GROUP BY a.account_type;";
        return jdbcTemplate.query(sql, new TransRowMapper());
    }

    public List<TransAmountDTO> findTransAmount(int amount){
        String sql = "Select txn_id as Transaction_ID, Amount, account_id as Sender_Account, related_account_id as Receiver_Account\n" +
                "from transactions\n" +
                "where amount > ?;";
        return jdbcTemplate.query(sql,new Object[]{amount}, new TransAmountRowMapper());
    }

    public List<TotalDepositDTO> findTotalDeposit(String type){
        String sql = "SELECT SUM(t.amount) AS total_deposits, month(t.txn_date) AS month  \n" +
                "FROM transactions t \n" +
                "WHERE t.type = ? \n" +
                "AND YEAR(t.txn_date) = YEAR(CURDATE()) \n" +
                "GROUP BY MONTH(t.txn_date) \n" +
                "ORDER BY month\n";
        return jdbcTemplate.query(sql,new Object[]{type}, new TotalDepoRowMapper());
    }
}
