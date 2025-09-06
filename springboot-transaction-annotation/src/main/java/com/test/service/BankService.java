package com.test.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import com.test.model.Account;
import com.test.repository.AccountRepository;
/**
 * How to Test

	Start TxA:
	bankService.withdraw(1L, 600);
	
	(It subtracts 600, sets balance = 400, but hasn’t committed yet)
	
	Meanwhile, TxB runs:
	bankService.checkBalance(1L);
	
	If using READ_UNCOMMITTED, it will show 400.
	TxA then throws an exception and rolls back → real balance is still 1000.
	
	TxB read a dirty value that never existed in committed state.
 */

@Service
public class BankService {
	

    private final AccountRepository repo;

    public BankService(AccountRepository repo) {
        this.repo = repo;
    }

    // Transaction A - Writer
    @Transactional
    public void withdraw(Long accountId, int amount) {
        Account acc = repo.findById(accountId).orElseThrow();
        acc.setBalance(acc.getBalance() - amount);
        repo.save(acc);

        // Simulate long processing before commit/rollback
        try { Thread.sleep(10000); } catch (InterruptedException e) {}
        if (amount > 500) {
            throw new RuntimeException("Rollback triggered");
        }
    }

    // Transaction B - Reader with READ_UNCOMMITTED
    @Transactional(isolation = Isolation.READ_UNCOMMITTED)
    public void checkBalance(Long accountId) {
        Account acc = repo.findById(accountId).orElseThrow();
        System.out.println("Balance seen: " + acc.getBalance());
    }
}