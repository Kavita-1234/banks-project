package com.example.banks.Accounts.Repository;

import com.example.banks.Accounts.DTO.MonthsDTO;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MonthsJDBC {

    private final JdbcTemplate jdbcTemplate;

    public MonthsJDBC(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<MonthsDTO> findCustomerNotPerformTransaction(){
        String sql = "select a.Account_id, a.opened_date as Open_Date, t.txn_id as Transaction_id \n" +
                "from accounts a\n" +
                "join transactions t on t.account_id =  a.account_id\n" +
                "where a.opened_date BETWEEN date_sub(curdate(), interval 3 month) and curdate()";
        return jdbcTemplate.query(sql, new MonthsRowMapper());
    }

    public List<MonthsDTO> findCustomersLoanAndFixedDeposit(String account_type, String status){
        String sql = "SELECT CONCAT(c.first_name, ' ', c.last_name) AS Customer_Name, l.amount AS Loan_Amount, a.balance AS Fixed_deposit_Balance\n" +
                "FROM accounts a\n" +
                "JOIN loans l ON l.customer_id = a.customer_id\n" +
                "JOIN customer c ON c.customer_id = l.customer_id\n" +
                "and a.account_type = ?" +
                "where l.status = ?";
        return jdbcTemplate.query(sql,new Object[]{account_type, status}, new MonthsRowMapper());
    }

}
