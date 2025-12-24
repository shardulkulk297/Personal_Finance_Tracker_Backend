package com.app.pft.controller;

import com.app.pft.entity.Loan;
import com.app.pft.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
public class LoanController {

    @Autowired
    private LoanService loanService;

    @PostMapping("/api/loan/create")
    public ResponseEntity<?> createLoan(@RequestBody Loan loan, Principal principal){
        return ResponseEntity.status(HttpStatus.CREATED).body(loanService.createLoan(loan, principal.getName()));
    }

    @PutMapping("/api/loan/update")
    public ResponseEntity<?> updateLoan(@RequestBody Loan loan){
        return ResponseEntity.status(HttpStatus.CREATED).body(loanService.updateLoanStatus(loan));
    }

}
