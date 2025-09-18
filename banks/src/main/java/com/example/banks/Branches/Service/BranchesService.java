package com.example.banks.Branches.Service;

import com.example.banks.Branches.Dto.BranchDTO;
import com.example.banks.Branches.Entity.BranchesEntity;
import com.example.banks.Branches.Repository.BranchJDBC;
import com.example.banks.Branches.Repository.BranchesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BranchesService {
    @Autowired
    BranchesRepository branchesRepository;

    @Autowired
    private BranchJDBC branchJDBC;

    public List<BranchesEntity> createBranch(List<BranchesEntity> branchesEntities) {
        return branchesRepository.saveAll(branchesEntities);
    }

    public BranchesEntity updateBranch(Long branch_id, BranchesEntity branchesEntity) {
        return branchesRepository.findById(branch_id)
                .map(existingBranch -> {
                    existingBranch.setBranch_name(branchesEntity.getBranch_name());
                    existingBranch.setCity(branchesEntity.getCity());
                    return branchesRepository.save(existingBranch);
                })
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "branch not found by given id" + branch_id
                        )
                );
    }


    public List<BranchDTO> getBranchAccounts(){
        return branchJDBC.findBranchAccounts();
    }

}
