package com.example.banks.Accounts.Repository;

import com.example.banks.Accounts.DTO.CustomerLoanDTO;
import com.example.banks.Accounts.DTO.MonthsDTO;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerLoanRowMapper implements RowMapper<CustomerLoanDTO> {

    @Override
    public CustomerLoanDTO mapRow(ResultSet rs, int rowNow) throws SQLException {
        CustomerLoanDTO cl = new CustomerLoanDTO();
        cl.setCustomerName(rs.getString("Customer_Name"));
        cl.setLoanAmount(rs.getInt("Loan_Amount"));
        cl.setFixedDepositeBalance(rs.getInt("Fixed_deposite_Balance"));
        return cl;
    }
}
