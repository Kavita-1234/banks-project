package com.example.banks.Customers.Repository;

import com.example.banks.Customers.DTO.LoanDTO;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class LoanRowMapper implements RowMapper<LoanDTO>{

    @Override
    public LoanDTO mapRow(ResultSet rs, int rowNow) throws SQLException {
        LoanDTO l = new LoanDTO();
        l.setCustomerName(rs.getString("Customer_Name"));
        l.setLoanAmount(rs.getInt("Loan_Amount"));
        l.setLast_Transaction_Date(rs.getDate("Last_Date"));
        return l;
    }

}
