package com.example.banks.Accounts.Service;

//import com.example.banks.Accounts.DTO.AccountsDTO;
import com.example.banks.Accounts.DTO.MonthsDTO;
import com.example.banks.Accounts.Entity.AccountsEntity;
//import com.example.banks.Accounts.Repository.AccountsJDBC;
import com.example.banks.Accounts.Repository.AccountsRepository;
import com.example.banks.Accounts.Repository.MonthsJDBC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountsService {

    @Autowired
    private AccountsRepository accountsRepository;

    @Autowired
    private MonthsJDBC monthsJDBC;

    //Create
    public List<AccountsEntity> createAccounts(List<AccountsEntity> accountsEntities){
        return accountsRepository.saveAll(accountsEntities);
    }

    //Update
    public AccountsEntity updateAccounts(Long account_id, AccountsEntity accountsEntity) {
        return accountsRepository.findById(account_id)
                .map(existingAccount -> {
                    existingAccount.setAccount_type(accountsEntity.getAccount_type());
                    existingAccount.setBalance(accountsEntity.getBalance());
                    existingAccount.setOpened_date(accountsEntity.getOpened_date());
                    return accountsRepository.save(existingAccount);
                })
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + account_id));
    }


    public List<MonthsDTO> getCustomersNotPerformTransaction(){
        return monthsJDBC.findCustomerNotPerformTransaction();
    }

    public List<MonthsDTO> getCustomersLoanAndFixedDeposit(String account_type, String status){
        return monthsJDBC.findCustomersLoanAndFixedDeposit(account_type, status);
    }
}
