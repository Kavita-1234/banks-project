package com.example.banks.Branches.Repository;

import com.example.banks.Branches.Entity.BranchesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BranchesRepository extends JpaRepository<BranchesEntity, Long> {
}
