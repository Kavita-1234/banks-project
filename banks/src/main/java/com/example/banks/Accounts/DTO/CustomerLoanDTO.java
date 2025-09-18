package com.example.banks.Accounts.DTO;

public class CustomerLoanDTO {

    private String customerName;
    private int loanAmount;
    private int fixedDepositeBalance;

    public CustomerLoanDTO() {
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

    public int getFixedDepositeBalance() {
        return fixedDepositeBalance;
    }

    public void setFixedDepositeBalance(int fixedDepositeBalance) {
        this.fixedDepositeBalance = fixedDepositeBalance;
    }
}
