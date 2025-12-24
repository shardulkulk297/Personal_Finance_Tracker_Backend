package com.app.pft.service;

import com.app.pft.entity.Account;
import com.app.pft.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;


    public Account addAccount(Account account) {
        account.setCreatedAt(LocalDateTime.now());
        return accountRepository.save(account);
    }

    public List<Account> getAccounts(String name) {

        List<Account> accounts = accountRepository.getAllAccounts(name);
        return accounts;
    }

    public Account getAccount(int accountId) {
        Account account = accountRepository.getAccount(accountId);
        return account;
    }
}
