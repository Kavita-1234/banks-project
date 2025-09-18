package com.example.banks.Transaction.Repository;

import com.example.banks.Transaction.Entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {
}
