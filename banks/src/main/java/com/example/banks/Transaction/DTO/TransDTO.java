package com.example.banks.Transaction.DTO;

public class TransDTO {

    private int averageTransactionAmount;
    private String  accountType;

    public TransDTO() {
    }

    public int getAverageTransactionAmount() {
        return averageTransactionAmount;
    }

    public void setAverageTransactionAmount(int averageTransactionAmount) {
        this.averageTransactionAmount = averageTransactionAmount;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
}
