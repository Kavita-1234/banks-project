package com.example.banks.Customers.Repository;

import com.example.banks.Customers.DTO.AccDTO;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class AccRowMapper implements RowMapper<AccDTO> {

    @Override
    public AccDTO mapRow(ResultSet rs, int rowNow) throws SQLException {
        AccDTO a = new AccDTO();
        a.setCustomerId(rs.getString("Customer_ID"));
        a.setFullName(rs.getString("Full_Name"));
        a.setTotalBalance(rs.getInt("Total_Balance"));
        return a;
    }


}
