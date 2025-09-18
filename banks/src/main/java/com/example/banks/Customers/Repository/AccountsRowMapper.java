package com.example.banks.Customers.Repository;

import com.example.banks.Customers.DTO.AccountDTO;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountsRowMapper implements RowMapper<AccountDTO> {

    @Override
    public AccountDTO mapRow(ResultSet rs, int rowNow) throws SQLException {
        AccountDTO a = new AccountDTO();
        a.setCustomerName(rs.getString("Customer_Name"));
        a.setAccountType(rs.getString("Account_Type"));
        a.setBalance(rs.getInt("Balance"));
        return a;
    }
}
