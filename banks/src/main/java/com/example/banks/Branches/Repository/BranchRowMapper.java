package com.example.banks.Branches.Repository;

import com.example.banks.Branches.Dto.BranchDTO;
import com.example.banks.Customers.DTO.AccDTO;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class BranchRowMapper implements RowMapper<BranchDTO> {

    @Override
    public BranchDTO mapRow(ResultSet rs, int rowNow) throws SQLException {
        BranchDTO b = new BranchDTO();
        b.setBranchName(rs.getString("Branch_Name"));
        b.setCity(rs.getString("City"));
        b.setTotalAccount(rs.getInt("Total_Accounts"));

        return b;
    }
}
