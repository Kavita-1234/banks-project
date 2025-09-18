package com.example.banks.Customers.Repository;

import com.example.banks.Customers.DTO.AccountDTO;
import com.example.banks.Customers.DTO.AccDTO;
import com.example.banks.Customers.DTO.CustomerDTO;
import com.example.banks.Customers.DTO.LoanDTO;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CustomerJDBC {

    private final JdbcTemplate jdbcTemplate;

    public CustomerJDBC(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<CustomerDTO> findAll(){
        String sql = "select * from customer";
        return jdbcTemplate.query(sql, new CustomerRowMapper());
    }

    public List<AccountDTO> findCustomersAccountTypeAndBalance(){
        String sql = "SELECT concat(c.first_name, \" \", c.last_name) as Customer_Name, a.Account_Type, a.Balance from customer c\n" +
                "join accounts a ON a.customer_id = c.customer_id;";
        return jdbcTemplate.query(sql, new AccountsRowMapper());
    }

    public List<AccDTO> findCustomerAccountsBalanceExceed(int minBalance){
        String sql = "SELECT c.Customer_ID, concat(c.first_name, \" \", c.last_name) as Full_Name, a.balance as Total_Balance\n" +
                "from customer c\n" +
                "join accounts a on a.customer_id = c.customer_id\n" +
                "WHERE a.balance > ?;";
        return jdbcTemplate.query(sql, new Object[]{minBalance},new AccRowMapper());
    }

    public List<LoanDTO> findByCustomerNotPerformTransaction(int year, String status){
        String sql = "SELECT CONCAT(c.first_name, \" \", c.last_name) AS Customer_Name, l.amount AS Loan_Amount, t.txn_date as Last_Date\n" +
                "FROM customer c\n" +
                "JOIN loans l ON l.customer_id = c.customer_id\n" +
                "LEFT JOIN accounts a ON a.customer_id = c.customer_id\n" +
                "LEFT JOIN transactions t ON t.account_id = a.account_id \n" +
                "WHERE YEAR(t.txn_date) <> ? and l.status = ?";
        return jdbcTemplate.query(sql,new Object[]{year, status}, new LoanRowMapper());
    }

}
