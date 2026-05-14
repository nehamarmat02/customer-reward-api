package com.example.reward.repo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.reward.model.CustomerTransaction;

public interface TransactionRepo extends JpaRepository<CustomerTransaction, Long> {
	List<CustomerTransaction> findByTransactionDateBetween(LocalDate startDate, LocalDate endDate);

}
