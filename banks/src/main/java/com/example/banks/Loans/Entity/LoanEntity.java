package com.example.banks.Loans.Entity;

import com.example.banks.Accounts.Const.AccountsEnum;
import com.example.banks.Customers.Entity.CustomerEntity;
import com.example.banks.Loans.Const.LoansEnum;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "loans")
public class LoanEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long loan_id;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private CustomerEntity customer;

    private int branch_id;
    private int amount;
    private float interest_rate;
    private Date start_date;
    private Date end_date;

    @Enumerated(EnumType.STRING)
    private LoansEnum status;

    public LoanEntity() {
    }

    public LoanEntity(long loan_id, CustomerEntity customer, int branch_id, int amount, Date start_date, float interest_rate, Date end_date, LoansEnum status) {
        this.loan_id = loan_id;
        this.customer = customer;
        this.branch_id = branch_id;
        this.amount = amount;
        this.start_date = start_date;
        this.interest_rate = interest_rate;
        this.end_date = end_date;
        this.status = status;
    }

    public long getLoan_id() {
        return loan_id;
    }

    public void setLoan_id(long loan_id) {
        this.loan_id = loan_id;
    }

    public CustomerEntity getCustomer() {
        return customer;
    }

    public void setCustomer(CustomerEntity customer) {
        this.customer = customer;
    }

    public int getBranch_id() {
        return branch_id;
    }

    public void setBranch_id(int branch_id) {
        this.branch_id = branch_id;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public float getInterest_rate() {
        return interest_rate;
    }

    public void setInterest_rate(float interest_rate) {
        this.interest_rate = interest_rate;
    }

    public Date getStart_date() {
        return start_date;
    }

    public void setStart_date(Date start_date) {
        this.start_date = start_date;
    }

    public Date getEnd_date() {
        return end_date;
    }

    public void setEnd_date(Date end_date) {
        this.end_date = end_date;
    }

    public LoansEnum getStatus() {
        return status;
    }

    public void setStatus(LoansEnum status) {
        this.status = status;
    }
}
