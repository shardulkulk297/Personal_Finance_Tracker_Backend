package com.app.pft.controller;

import com.app.pft.entity.Account;
import com.app.pft.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping("/api/account/add")
    public ResponseEntity<?> addAccount(@RequestBody Account account){
        return ResponseEntity.status(HttpStatus.CREATED).body(accountService.addAccount(account));
    }

    @GetMapping("/api/account/getAccounts")
    public ResponseEntity<?> getAccounts(Principal principal){
        return ResponseEntity.status(HttpStatus.OK).body(accountService.getAccounts(principal.getName()));
    }

    @GetMapping("/api/account/getAccount/{accountId}")
    public ResponseEntity<?> getAccount(@PathVariable int accountId){
        return ResponseEntity.status(HttpStatus.OK).body(accountService.getAccount(accountId));
    }


}
