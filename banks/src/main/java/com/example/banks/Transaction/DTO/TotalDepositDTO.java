package com.example.banks.Transaction.DTO;

import java.util.Date;

public class TotalDepositDTO {

    private int totalDeposit;
    private Date Month;

    public TotalDepositDTO() {
    }

    public int getTotalDeposit() {
        return totalDeposit;
    }

    public void setTotalDeposit(int totalDeposit) {
        this.totalDeposit = totalDeposit;
    }

    public Date getMonth() {
        return Month;
    }

    public void setMonth(Date month) {
        Month = month;
    }
}
