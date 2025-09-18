package com.example.banks.Transaction.ApiResource;

import com.example.banks.Transaction.DTO.TotalDepositDTO;
import com.example.banks.Transaction.DTO.TransAmountDTO;
import com.example.banks.Transaction.DTO.TransDTO;
import com.example.banks.Transaction.Entity.TransactionEntity;
import com.example.banks.Transaction.Repository.TransactionRepository;
import com.example.banks.Transaction.Service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/trans")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private TransactionRepository transactionRepository;

    // Create multiple transactions
    @PostMapping("/create-trans")
    public List<TransactionEntity> createTrans(@RequestBody List<TransactionEntity> transactionEntities) {
        return transactionService.createTrans(transactionEntities);
    }

    // Update single transaction
    @PutMapping("/update-trans/{txn_id}")
    public ResponseEntity<TransactionEntity> updateTrans(@PathVariable Long txn_id, @RequestBody TransactionEntity transactionEntity) {
        TransactionEntity updatedTran = transactionService.updateTrans(txn_id, transactionEntity);
        return ResponseEntity.ok(updatedTran);
    }

    @DeleteMapping("/trans/{txn_id}")
    public ResponseEntity<TransactionEntity> deleteTrans(@PathVariable Long txn_id) {
        TransactionEntity existing = transactionRepository.findById(txn_id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Transaction not found with id: " + txn_id
                ));

        // First fetch details
        transactionRepository.delete(existing); // Then delete

        return ResponseEntity.ok(existing); // return deleted object details
    }


    @GetMapping("/get-trans-jdbc")
    public ResponseEntity<List<TransDTO>> getByCalculateAvrageTransactionPerAccount(){
        List<TransDTO> result = transactionService.getByCalculateAvrageTransactionPerAccount();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/get-trans-amount-jdbc")
    public ResponseEntity<List<TransAmountDTO>> getTransAmount(@RequestParam int amount){
        List<TransAmountDTO> result = transactionService.getTransAmount(amount);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/get-total-deposit-jdbc")
    public ResponseEntity<List<TotalDepositDTO>> getTotalDeposit(@RequestParam String type){
        List<TotalDepositDTO> result = transactionService.getTotalDeposit(type);
        return ResponseEntity.ok(result);
    }
}
