package com.example.banks.Transaction.Repository;

import com.example.banks.Branches.Dto.BranchDTO;
import com.example.banks.Transaction.DTO.TransDTO;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class TransRowMapper implements RowMapper<TransDTO> {

    @Override
    public TransDTO mapRow(ResultSet rs, int rowNow) throws SQLException {
        TransDTO t = new TransDTO();
        t.setAverageTransactionAmount(rs.getInt("Average_Transaction_Amount"));
        t.setAccountType(rs.getString("Account_type"));
        return t;
    }
}
