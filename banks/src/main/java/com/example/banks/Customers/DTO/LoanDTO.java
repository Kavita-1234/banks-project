package com.example.banks.Customers.DTO;

import java.util.Date;

public class LoanDTO {

    private String customerName;
    private int loanAmount;
    private Date last_Transaction_Date;

    public LoanDTO() {
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(int loanAmount) {
        this.loanAmount = loanAmount;
    }

    public Date getLast_Transaction_Date() {
        return last_Transaction_Date;
    }

    public void setLast_Transaction_Date(Date last_Transaction_Date) {
        this.last_Transaction_Date = last_Transaction_Date;
    }
}
