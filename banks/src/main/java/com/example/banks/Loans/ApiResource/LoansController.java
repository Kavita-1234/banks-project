package com.example.banks.Loans.ApiResource;

import com.example.banks.Loans.Entity.LoanEntity;
import com.example.banks.Loans.Repository.LoansRepository;
import com.example.banks.Loans.Service.LoansService;
import com.example.banks.Transaction.Entity.TransactionEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/loan-detail")

public class LoansController {

    @Autowired
    private LoansService loansService;

    @Autowired
    private LoansRepository loansRepository;

    @PostMapping("/create-loan")
    public List<LoanEntity> createLoan(@RequestBody List<LoanEntity> loanEntity) {
        return loansService.createLoan(loanEntity);
    }

    @PutMapping("/update-loan/{loan_id}")
    public ResponseEntity<LoanEntity> updateLoan(@PathVariable long loan_id, @RequestBody LoanEntity loanEntity) {
        LoanEntity updatedLoan = loansService.updateLoan(loan_id, loanEntity);
        return ResponseEntity.ok(updatedLoan);
    }

    @DeleteMapping("/loan/{loan_id}")
    public ResponseEntity<LoanEntity> deleteLoan(@PathVariable Long loan_id) {
        LoanEntity existing = loansRepository.findById(loan_id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Loan not found with id: " + loan_id
                ));

        // First fetch details
        loansRepository.delete(existing); // Then delete

        return ResponseEntity.ok(existing); // return deleted object details
    }

}
