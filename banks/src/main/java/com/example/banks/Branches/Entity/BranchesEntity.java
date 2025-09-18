package com.example.banks.Branches.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "branches")
public class BranchesEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int branch_id;
    private String branch_name;
    private String city;

    public BranchesEntity() {
    }

    public BranchesEntity(int branch_id, String branch_name, String city) {
        this.branch_id = branch_id;
        this.branch_name = branch_name;
        this.city = city;
    }

    public int getBranch_id() {
        return branch_id;
    }

    public void setBranch_id(int branch_id) {
        this.branch_id = branch_id;
    }

    public String getBranch_name() {
        return branch_name;
    }

    public void setBranch_name(String branch_name) {
        this.branch_name = branch_name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}

