package com.example.Task9.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Task9.Entity.Account;
import java.util.List;

public interface AccountRepository extends JpaRepository<Account,Integer> {
    boolean existsByAccountNumber(String accountNumber);
    boolean existsByAccountNumberAndAccountIdNot(String accountNumber,int accountId);
    List<Account> findByAccountType(String accountType);
    List<Account> findByBalanceGreaterThan(double balance);
}