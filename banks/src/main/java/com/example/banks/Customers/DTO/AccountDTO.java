package com.example.banks.Customers.DTO;

public class AccountDTO {

    private String customerName;
    private String accountType;
    private int Balance;

    public AccountDTO() {
    }

    public AccountDTO(String customer_Name, String account_Type, int balance) {
        customerName = customer_Name;
        accountType = account_Type;
        Balance = balance;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public int getBalance() {
        return Balance;
    }

    public void setBalance(int balance) {
        Balance = balance;
    }
}
