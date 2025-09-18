package com.example.banks.Accounts.Repository;

import com.example.banks.Accounts.Entity.AccountsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface AccountsRepository extends JpaRepository<AccountsEntity, Long> {

//    List<AccountsEntity> findByTransanction();

//    List<AccountsEntity> findByLoanAndFixedDeposit();

    AccountsEntity findByBalance(int balance);


}
