package com.example.banks.Loans.DTO;

import java.util.Date;

public class LoansDTO {

    private int loan_id;
    private int customer_id;
    private int branch_id;
    private int amount;
    private float interest_rate;
    private Date start_date;
    private Date end_date;

    public LoansDTO(int loan_id, int customer_id, int branch_id, int amount, float interest_rate, Date start_date, Date end_date) {
        this.loan_id = loan_id;
        this.customer_id = customer_id;
        this.branch_id = branch_id;
        this.amount = amount;
        this.interest_rate = interest_rate;
        this.start_date = start_date;
        this.end_date = end_date;
    }

    public int getLoan_id() {
        return loan_id;
    }

    public void setLoan_id(int loan_id) {
        this.loan_id = loan_id;
    }

    public int getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(int customer_id) {
        this.customer_id = customer_id;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public int getBranch_id() {
        return branch_id;
    }

    public void setBranch_id(int branch_id) {
        this.branch_id = branch_id;
    }

    public float getInterest_rate() {
        return interest_rate;
    }

    public void setInterest_rate(float interest_rate) {
        this.interest_rate = interest_rate;
    }

    public Date getEnd_date() {
        return end_date;
    }

    public void setEnd_date(Date end_date) {
        this.end_date = end_date;
    }

    public Date getStart_date() {
        return start_date;
    }

    public void setStart_date(Date start_date) {
        this.start_date = start_date;
    }
}
