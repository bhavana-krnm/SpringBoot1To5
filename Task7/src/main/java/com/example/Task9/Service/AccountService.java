package com.example.Task9.Service;

import org.springframework.stereotype.Service;
import com.example.Task9.DAO.AccountDAO;
import com.example.Task9.Entity.Account;
import java.util.List;

@Service
public class AccountService {
    private final AccountDAO dao;

    public AccountService(AccountDAO dao) {
        this.dao=dao;
    }

    public Account addAccount(Account account) {
        if(dao.existsByAccountNumber(account.getAccountNumber())) {
            throw new IllegalArgumentException("Account number already exists");
        }
        return dao.save(account);
    }

    public List<Account> getAllAccounts() {
        return dao.findAll();
    }

    public Account getAccountById(int id) {
        return dao.findById(id).orElse(null);
    }

    public Account updateAccount(int id,Account account) {
        Account existing=dao.findById(id).orElse(null);

        if(existing==null) {
            return null;
        }

        if(dao.existsByAccountNumberAndAccountIdNot(account.getAccountNumber(),id)) {
            throw new IllegalArgumentException("Account number already exists");
        }

        account.setAccountId(id);
        return dao.save(account);
    }

    public boolean deleteAccount(int id) {
        Account account=dao.findById(id).orElse(null);

        if(account==null) {
            return false;
        }

        dao.delete(account);
        return true;
    }

    public List<Account> getByAccountType(String type) {
        return dao.findByAccountType(type);
    }

    public List<Account> getAccountsAbove100000() {
        return dao.findByBalanceGreaterThan(100000);
    }
}