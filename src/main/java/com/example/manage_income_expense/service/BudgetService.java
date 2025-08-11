package com.example.manage_income_expense.service;

import com.example.manage_income_expense.repository.BudgetRepository;
import com.example.manage_income_expense.repository.CategoryRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class BudgetService {
    BudgetRepository budgetRepository;
}
