package com.example.banking.controller;

import com.example.banking.model.Account;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final Map<String, Account> accounts = new HashMap<>();

    public AccountController() {
        accounts.put("1001", new Account("1001", "Sravani", 5000.0));
        accounts.put("1002", new Account("1002", "Ravi", 8000.0));
    }

    @GetMapping
    public Collection<Account> getAllAccounts() {
        return accounts.values();
    }

    @GetMapping("/{id}")
    public Account getAccountById(@PathVariable String id) {
        return accounts.get(id);
    }

    @PostMapping
    public Account createAccount(@RequestBody Account account) {
        accounts.put(account.getAccountNumber(), account);
        return account;
    }
}

