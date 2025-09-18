package com.example.banks.Transaction.Entity;

import com.example.banks.Accounts.Entity.AccountsEntity;
import com.example.banks.Transaction.Const.TransEnum;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "transactions" )
public class TransactionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long txn_id;

    @ManyToOne
    @JoinColumn(name = "account_id")  // foreign key column
    private AccountsEntity account;
    private int amount;
    private Date txn_date;

    @ManyToOne
    @JoinColumn(name = "related_account_id")
    private AccountsEntity relatedAccount;

    @Enumerated(EnumType.STRING)  // store enum as string in DB
    private TransEnum type;

    public TransactionEntity() {
    }

    public TransactionEntity(Long txn_id, AccountsEntity account, Date txn_date, int amount, AccountsEntity relatedAccount, TransEnum type) {
        this.txn_id = txn_id;
        this.account = account;
        this.txn_date = txn_date;
        this.amount = amount;
        this.relatedAccount = relatedAccount;
        this.type = type;
    }

    public Long getTxn_id() {
        return txn_id;
    }

    public void setTxn_id(Long txn_id) {
        this.txn_id = txn_id;
    }

    public AccountsEntity getAccount() {
        return account;
    }

    public void setAccount(AccountsEntity account) {
        this.account = account;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public AccountsEntity getRelatedAccount() {
        return relatedAccount;
    }

    public void setRelatedAccount(AccountsEntity relatedAccount) {
        this.relatedAccount = relatedAccount;
    }

    public Date getTxn_date() {
        return txn_date;
    }

    public void setTxn_date(Date txn_date) {
        this.txn_date = txn_date;
    }

    public TransEnum getType() {
        return type;
    }

    public void setType(TransEnum type) {
        this.type = type;
    }
}