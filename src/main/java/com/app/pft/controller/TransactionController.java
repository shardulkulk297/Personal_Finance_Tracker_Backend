package com.app.pft.controller;

import com.app.pft.entity.Transaction;
import com.app.pft.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDate;

@RestController
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/api/transaction/add")
    public ResponseEntity<?> addTransaction(@RequestBody Transaction transaction, Principal principal){
        return ResponseEntity.status(HttpStatus.CREATED).body(transactionService.addTransaction(transaction, principal.getName()));
    }

    @GetMapping("/api/transaction/getAll")
    public ResponseEntity<?> getAllTransactions(Principal principal){
        return ResponseEntity.status(HttpStatus.OK).body(transactionService.getAllTransactions(principal.getName()));
    }

    @GetMapping("/api/transaction/getAccountTransactions")
    public ResponseEntity<?> getAllAcountTransactions(@RequestParam int accountId, Principal principal){
        return ResponseEntity.status(HttpStatus.OK).body(transactionService.getAccountTransactions(accountId, principal.getName()));
    }

    @GetMapping("/api/transaction/getByDate")
    public ResponseEntity<?> getTransactionsByDate(@RequestParam LocalDate startDate, @RequestParam LocalDate endDate, Principal principal){
        return ResponseEntity.status(HttpStatus.OK).body(transactionService.getTransactionsByDate(startDate, endDate, principal.getName()));
    }
}
