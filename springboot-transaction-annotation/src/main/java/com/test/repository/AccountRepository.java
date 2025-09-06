package com.test.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.test.model.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {
}
