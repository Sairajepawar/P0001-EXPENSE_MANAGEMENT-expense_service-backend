package com.sairaj.expense.tracker.repository;

import com.sairaj.expense.tracker.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface ExpenseRepository extends JpaRepository<Expense, UUID> {
    List<Expense> findByExpenseDateBetweenAndUserid(Instant from, Instant to, UUID userId);

    List<Expense> findByUserid(UUID userId);
}
