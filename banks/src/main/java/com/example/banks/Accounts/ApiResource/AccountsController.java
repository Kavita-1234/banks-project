package com.example.banks.Accounts.ApiResource;

//import com.example.banks.Accounts.DTO.AccountsDTO;
import com.example.banks.Accounts.DTO.MonthsDTO;
import com.example.banks.Accounts.Entity.AccountsEntity;
//import com.example.banks.Accounts.Repository.AccountsJDBC;
import com.example.banks.Accounts.Repository.AccountsRepository;
import com.example.banks.Accounts.Service.AccountsService;
import com.example.banks.GlobalExceptionHandleer.GlobalException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountsController {

    @Autowired
    private AccountsService accountsService;

    @Autowired
    private AccountsRepository accountsRepository;

    //create
    @PostMapping("/create-Accounts")
    public List<AccountsEntity> createAccounts(@RequestBody List<AccountsEntity> accountsEntities) {
        return accountsService.createAccounts(accountsEntities);
    }

    //update
    @PutMapping("/update-accounts/{account_id}")
    public ResponseEntity<AccountsEntity> updateAccounts(@PathVariable Long account_id, @RequestBody AccountsEntity accountsEntity) {
        AccountsEntity updatedAcc = accountsService.updateAccounts(account_id, accountsEntity);
        return ResponseEntity.ok(updatedAcc);
    }


    //delete
    @Transactional
    @DeleteMapping("/account/{account_id}")
    public ResponseEntity<AccountsEntity> deleteAccount(@PathVariable Long account_id) {
        AccountsEntity existing = accountsRepository.findById(account_id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Account not found with id: " + account_id
                ));

        // First fetch details
        accountsRepository.delete(existing); // Then delete

        return ResponseEntity.ok(existing); // return deleted object details
    }

    @GetMapping("/get-month-jdbc")
    public ResponseEntity<List<MonthsDTO>> getCustomersNotPerformTransaction(){
        List<MonthsDTO> result = accountsService.getCustomersNotPerformTransaction();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/get-cust-loan-jdbc")
    public ResponseEntity<List<MonthsDTO>> getCustomersLoanAndFixedDeposit(@RequestParam String account_type, @RequestParam String status){
        List<MonthsDTO> result = accountsService.getCustomersLoanAndFixedDeposit(account_type, status);
        return ResponseEntity.ok(result);
    }

}
