package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Loan;
import com.examly.springapp.repository.LoanRepo;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    @Autowired
    private LoanRepo loanRepo;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Loan addLoan(@RequestBody Loan loan) {
        return loanRepo.save(loan);
    }

    @GetMapping
    public List<Loan> getAllLoans() {
        return loanRepo.findAll();
    }

    @GetMapping("/{id}")
    public Loan getLoanById(@PathVariable Long id) {
        return loanRepo.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Loan updateLoan(@PathVariable Long id, @RequestBody Loan updated) {
        Loan existing = loanRepo.findById(id).orElse(null);
        if (existing == null) return null;
        existing.setLoanAmount(updated.getLoanAmount());
        existing.setInterestRate(updated.getInterestRate());
        existing.setTenureMonths(updated.getTenureMonths());
        existing.setStatus(updated.getStatus());
        return loanRepo.save(existing);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<?> getLoansByStatus(@PathVariable String status) {
        List<Loan> loans = loanRepo.findByStatus(status);
        return loans.isEmpty()
                ? ResponseEntity.status(HttpStatus.NO_CONTENT).body("No loans found")
                : ResponseEntity.ok(loans);
    }
}
