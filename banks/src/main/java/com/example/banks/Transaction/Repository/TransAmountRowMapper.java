package com.example.banks.Transaction.Repository;

import com.example.banks.Transaction.DTO.TransAmountDTO;
import com.example.banks.Transaction.DTO.TransDTO;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class TransAmountRowMapper implements RowMapper<TransAmountDTO> {

    @Override
    public TransAmountDTO mapRow(ResultSet rs, int rowNow) throws SQLException {
        TransAmountDTO ta = new TransAmountDTO();
        ta.setTransactionId(rs.getInt("Transaction_ID"));
        ta.setAmount(rs.getInt("Amount"));
        ta.setSenderAccount(rs.getInt("Sender_Account"));
        ta.setReceiverAccount(rs.getInt("Receiver_Account"));
        return ta;
    }

}
