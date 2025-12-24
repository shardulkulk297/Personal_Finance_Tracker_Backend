package com.app.pft.repository;

import com.app.pft.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AccountRepository extends JpaRepository<Account, Integer> {
    @Query("Select a from Account a WHERE a.user.username = ?1")
    List<Account> getAllAccounts(String name);

    @Query("Select a from Account a WHERE a.id = ?1")
    Account getAccount(int accountId);
}
