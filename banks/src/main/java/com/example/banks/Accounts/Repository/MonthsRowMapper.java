package com.example.banks.Accounts.Repository;

import com.example.banks.Accounts.DTO.MonthsDTO;
import com.example.banks.Customers.DTO.AccountDTO;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class MonthsRowMapper implements RowMapper<MonthsDTO> {

    @Override
    public MonthsDTO mapRow(ResultSet rs, int rowNow) throws SQLException {
        MonthsDTO m = new MonthsDTO();
        m.setAccount_id(rs.getInt("Account_Id"));
        m.setOpenDate(rs.getDate("Open_Date"));
        m.setTransactionId(rs.getInt("Transaction_Id"));
        return m;
    }
}
