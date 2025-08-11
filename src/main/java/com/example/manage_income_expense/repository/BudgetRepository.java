package com.example.manage_income_expense.repository;

import com.example.manage_income_expense.entity.Budget;
import com.example.manage_income_expense.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BudgetRepository extends JpaRepository<Budget, Long> {
}
