package com.github.WeslleyMR.backend.repository;

import com.github.WeslleyMR.backend.domain.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
