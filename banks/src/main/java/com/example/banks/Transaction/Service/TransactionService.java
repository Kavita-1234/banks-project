package com.example.banks.Transaction.Service;

import com.example.banks.Accounts.Entity.AccountsEntity;
import com.example.banks.Accounts.Repository.AccountsRepository;
import com.example.banks.Transaction.DTO.TotalDepositDTO;
import com.example.banks.Transaction.DTO.TransAmountDTO;
import com.example.banks.Transaction.DTO.TransDTO;
import com.example.banks.Transaction.Entity.TransactionEntity;
import com.example.banks.Transaction.Repository.TransJDBC;
import com.example.banks.Transaction.Repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AccountsRepository accountsRepository;

    @Autowired
    private TransJDBC transJDBC;

    // Create multiple transactions
    public List<TransactionEntity> createTrans(List<TransactionEntity> transactionEntities) {
        return transactionRepository.saveAll(transactionEntities);
    }

    // Update transaction by ID
    public TransactionEntity updateTrans(Long txn_id, TransactionEntity transactionEntity) {
        return transactionRepository.findById(txn_id)
                .map(existingTrans -> {
                    AccountsEntity account = accountsRepository.findById(transactionEntity.getAccount().getAccount_id())
                            .orElseThrow(() -> new RuntimeException("Account not found with id: " + transactionEntity.getAccount().getAccount_id()));
                    existingTrans.setAccount(account);

                    existingTrans.setAmount(transactionEntity.getAmount());
                    existingTrans.setType(transactionEntity.getType());
                    existingTrans.setTxn_date(transactionEntity.getTxn_date());

                    if (transactionEntity.getRelatedAccount() != null) {
                        AccountsEntity related = accountsRepository.findById(transactionEntity.getRelatedAccount().getAccount_id())
                                .orElseThrow(() -> new RuntimeException("Related account not found with id: " + transactionEntity.getRelatedAccount().getAccount_id()));
                        existingTrans.setRelatedAccount(related);
                    } else {
                        existingTrans.setRelatedAccount(null);
                    }

                    return transactionRepository.save(existingTrans);
                })
                .orElseThrow(() -> new RuntimeException("Transaction not found with id: " + txn_id));
    }


    // Delete transaction
    public void deleteTrans(Long txn_id) {
        transactionRepository.deleteById(txn_id);
    }

    public List<TransDTO> getByCalculateAvrageTransactionPerAccount(){
        return transJDBC.calculateAvgrageTransactionPerAccount();
    }

    public List<TransAmountDTO> getTransAmount(int amount){
        return transJDBC.findTransAmount(amount);
    }

    public List<TotalDepositDTO> getTotalDeposit(String type){
        return transJDBC.findTotalDeposit(type);
    }



}
