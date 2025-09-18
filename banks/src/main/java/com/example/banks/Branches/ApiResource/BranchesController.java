package com.example.banks.Branches.ApiResource;

import com.example.banks.Branches.Dto.BranchDTO;
import com.example.banks.Branches.Entity.BranchesEntity;
import com.example.banks.Branches.Repository.BranchesRepository;
import com.example.banks.Branches.Service.BranchesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/branch")
public class BranchesController {

    @Autowired
    private BranchesService branchesService;

    @Autowired
    private BranchesRepository branchesRepository;


    @PostMapping("/create-branch")
    public List<BranchesEntity> createBranch(@RequestBody List<BranchesEntity> branchesEntities) {
        return branchesService.createBranch(branchesEntities);
    }

    @PutMapping("/update-branch/{branch_id}")
    public ResponseEntity<BranchesEntity> updateBranch(@PathVariable Long branch_id, @RequestBody BranchesEntity branchesEntity) {
        BranchesEntity updatedBranchs = branchesService.updateBranch(branch_id, branchesEntity);
        return ResponseEntity.ok(updatedBranchs);
    }



    @DeleteMapping("/branch/{branch_id}")
    public ResponseEntity<BranchesEntity> deleteBranch(@PathVariable Long branch_id) {
        BranchesEntity existing = branchesRepository.findById(branch_id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Transaction not found with id: " + branch_id));

        // First fetch details
        branchesRepository.delete(existing); // Then delete

        return ResponseEntity.ok(existing); // return deleted object details
    }


    @GetMapping("/get-branch-jdbc")
    public ResponseEntity<List<BranchDTO>> getBranchAccounts(){
        List<BranchDTO> result = branchesService.getBranchAccounts();
        return ResponseEntity.ok(result);
    }
}

