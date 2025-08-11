package com.example.manage_income_expense.service;

import com.example.manage_income_expense.repository.TransactionRepository;
import com.example.manage_income_expense.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class TransactionService {
    TransactionRepository transactionRepository;
}
