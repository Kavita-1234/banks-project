package com.example.banks.Loans.Repository;

import com.example.banks.Loans.Entity.LoanEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoansRepository extends JpaRepository<LoanEntity, Long> {
}
