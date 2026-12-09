package com.example.Task9.Controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import com.example.Task9.Entity.Account;
import com.example.Task9.Service.AccountService;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private final AccountService service;

    public AccountController(AccountService service) {
        this.service=service;
    }

    @PostMapping
    public ResponseEntity<?> addAccount(@RequestBody Account account) {
        try {
            return ResponseEntity.ok(service.addAccount(account));
        } catch(IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public List<Account> getAllAccounts() {
        return service.getAllAccounts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getAccountById(@PathVariable int id) {
        Account account=service.getAccountById(id);
        if(account==null) {
            return ResponseEntity.status(404).body("Account not found");
        }
        return ResponseEntity.ok(account);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAccount(@PathVariable int id,@RequestBody Account account) {
        try {
            Account updated=service.updateAccount(id,account);
            if(updated==null) {
                return ResponseEntity.status(404).body("Account not found");
            }
            return ResponseEntity.ok(updated);
        } catch(IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAccount(@PathVariable int id) {
        if(!service.deleteAccount(id)) {
            return ResponseEntity.status(404).body("Account not found");
        }
        return ResponseEntity.ok("Account deleted successfully");
    }

    @GetMapping("/type/{accountType}")
    public List<Account> getByAccountType(@PathVariable String accountType) {
        return service.getByAccountType(accountType);
    }

    @GetMapping("/balance/above100000")
    public List<Account> getAccountsAbove100000() {
        return service.getAccountsAbove100000();
    }
}