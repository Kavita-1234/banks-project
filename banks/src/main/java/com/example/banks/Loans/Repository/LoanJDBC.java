package com.example.banks.Loans.Repository;

import com.example.banks.Loans.DTO.LoansDTO;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class LoanJDBC {

    private final JdbcTemplate jdbcTemplate;

    public LoanJDBC(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<LoansDTO> findAll(){
        String sql = "select * from loans";
        return null;
    }
}
