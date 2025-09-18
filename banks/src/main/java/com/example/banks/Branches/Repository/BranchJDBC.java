package com.example.banks.Branches.Repository;

import com.example.banks.Branches.Dto.BranchDTO;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BranchJDBC {

    private final JdbcTemplate jdbcTemplate;

    public BranchJDBC(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<BranchDTO> findBranchAccounts(){
        String sql = "select b.Branch_Name , b.City, count(a.account_id) as Total_Accounts from branches b\n" +
                "join accounts a on a.branch_id = b.branch_id\n" +
                "Group By b.branch_id;";
        return jdbcTemplate.query(sql, new BranchRowMapper());
    }

}
