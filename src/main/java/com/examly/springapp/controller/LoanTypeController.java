package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.LoanType;
import com.examly.springapp.repository.LoanTypeRepo;

@RestController
@RequestMapping("/api/loantypes")
public class LoanTypeController {

    @Autowired
    private LoanTypeRepo loanTypeRepo;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LoanType addLoanType(@RequestBody LoanType loanType) {
        return loanTypeRepo.save(loanType);
    }

    @GetMapping
    public List<LoanType> getAllLoanTypes() {
        return loanTypeRepo.findAll();
    }

    @PutMapping("/{id}")
    public LoanType updateLoanType(@PathVariable Long id, @RequestBody LoanType updated) {
        LoanType existing = loanTypeRepo.findById(id).orElse(null);
        if (existing == null) return null;
        existing.setTypeName(updated.getTypeName());
        existing.setDescription(updated.getDescription());
        existing.setInterestRate(updated.getInterestRate());
        return loanTypeRepo.save(existing);
    }
}
