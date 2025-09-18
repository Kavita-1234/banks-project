package com.example.banks.Transaction.Repository;

import com.example.banks.Transaction.DTO.TotalDepositDTO;
import com.example.banks.Transaction.DTO.TransDTO;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class TotalDepoRowMapper implements RowMapper<TotalDepositDTO> {

    @Override
    public TotalDepositDTO mapRow(ResultSet rs, int rowNow) throws SQLException {
        TotalDepositDTO td = new TotalDepositDTO();
        td.setTotalDeposit(rs.getInt("Total_Deposit"));
        td.setMonth(rs.getDate("Month"));
        return td;
    }
}
