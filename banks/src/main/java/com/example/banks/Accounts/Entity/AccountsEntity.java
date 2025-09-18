package com.example.banks.Accounts.Entity;

import com.example.banks.Accounts.Const.AccountsEnum;
import com.example.banks.Branches.Entity.BranchesEntity;
import com.example.banks.Customers.Entity.CustomerEntity;
import com.example.banks.Transaction.Entity.TransactionEntity;
import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "accounts")
public class AccountsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int account_id;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private CustomerEntity customerEntity;

    @ManyToOne()
    @JoinColumn(name = "branch_id")
    private BranchesEntity branchesEntity;

    @Enumerated(EnumType.STRING)  // Store enum as string in DB
    private AccountsEnum account_type;

    private int balance;
    private Date opened_date;


    public AccountsEntity() {
    }

    public AccountsEntity(int account_id, BranchesEntity branchesEntity, CustomerEntity customerEntity, AccountsEnum account_type, Date opened_date, int balance) {
        this.account_id = account_id;
        this.branchesEntity = branchesEntity;
        this.customerEntity = customerEntity;
        this.account_type = account_type;
        this.opened_date = opened_date;
        this.balance = balance;

    }

    public long getAccount_id() {
        return account_id;
    }

    public void setAccount_id(int account_id) {
        this.account_id = account_id;
    }

    public CustomerEntity getCustomerEntity() {
        return customerEntity;
    }

    public void setCustomerEntity(CustomerEntity customerEntity) {
        this.customerEntity = customerEntity;
    }

    public BranchesEntity getBranchesEntity() {
        return branchesEntity;
    }

    public void setBranchesEntity(BranchesEntity branchesEntity) {
        this.branchesEntity = branchesEntity;
    }

    public AccountsEnum getAccount_type() {
        return account_type;
    }

    public void setAccount_type(AccountsEnum account_type) {
        this.account_type = account_type;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public Date getOpened_date() {
        return opened_date;
    }

    public void setOpened_date(Date opened_date) {
        this.opened_date = opened_date;
    }
}

