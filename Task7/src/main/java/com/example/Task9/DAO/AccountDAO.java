package com.example.Task9.DAO;

import org.springframework.stereotype.Repository;
import com.example.Task9.Entity.Account;
import com.example.Task9.Repository.AccountRepository;
import java.util.List;
import java.util.Optional;

@Repository
public class AccountDAO {
    private final AccountRepository repository;

    public AccountDAO(AccountRepository repository) {
        this.repository=repository;
    }

    public Account save(Account account) {
        return repository.save(account);
    }

    public List<Account> findAll() {
        return repository.findAll();
    }

    public Optional<Account> findById(int id) {
        return repository.findById(id);
    }

    public void delete(Account account) {
        repository.delete(account);
    }

    public boolean existsByAccountNumber(String number) {
        return repository.existsByAccountNumber(number);
    }

    public boolean existsByAccountNumberAndAccountIdNot(String number,int id) {
        return repository.existsByAccountNumberAndAccountIdNot(number,id);
    }

    public List<Account> findByAccountType(String type) {
        return repository.findByAccountType(type);
    }

    public List<Account> findByBalanceGreaterThan(double balance) {
        return repository.findByBalanceGreaterThan(balance);
    }
}