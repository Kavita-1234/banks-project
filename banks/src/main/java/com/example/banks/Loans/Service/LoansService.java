package com.example.banks.Loans.Service;

import com.example.banks.Accounts.Entity.AccountsEntity;
import com.example.banks.Loans.Repository.LoansRepository;
import com.example.banks.Loans.Entity.LoanEntity;
import com.example.banks.Transaction.Entity.TransactionEntity;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoansService {

    @Autowired
    LoansRepository loansRepository;

    public List<LoanEntity> createLoan(List<LoanEntity> loanEntity) {
        return loansRepository.saveAll(loanEntity);
    }


    public LoanEntity updateLoan(Long loan_id, LoanEntity loanEntity) {
        return loansRepository.findById(loan_id)
                .map(existingLoan -> {

                    // Update basic fields
                    existingLoan.setAmount(loanEntity.getAmount());
                    existingLoan.setBranch_id(loanEntity.getBranch_id());
                    existingLoan.setStart_date(loanEntity.getStart_date());
                    existingLoan.setEnd_date(loanEntity.getEnd_date());
                    existingLoan.setInterest_rate(loanEntity.getInterest_rate());
                    existingLoan.setStatus(loanEntity.getStatus());

                    // Update customer if provided
                    if (loanEntity.getCustomer() != null) {
                        existingLoan.setCustomer(loanEntity.getCustomer());
                    }

                    // Save and return updated loan
                    return loansRepository.save(existingLoan);
                })
                .orElseThrow(() -> new RuntimeException("Loan not found with id: " + loan_id));
    }

}
