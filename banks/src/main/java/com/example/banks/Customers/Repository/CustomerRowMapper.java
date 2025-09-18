package com.example.banks.Customers.Repository;

import com.example.banks.Customers.DTO.AccountDTO;
import com.example.banks.Customers.DTO.CustomerDTO;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerRowMapper implements RowMapper<CustomerDTO> {

    @Override
    public CustomerDTO mapRow(ResultSet rs, int rowNow) throws SQLException{
        CustomerDTO c = new CustomerDTO();
        c.setCustomer_id(rs.getInt("customer_id"));
        c.setFirst_name(rs.getString("first_name"));
        c.setLast_name(rs.getString("last_name"));
        c.setEmail(rs.getString("email"));
        c.setPhone(rs.getString("phone"));
        c.setJoin_date(rs.getDate("join_date"));
        c.setAccount_type(rs.getString("account_type"));
        c.setBalance(rs.getInt("balance"));
        return c;

    }



}
