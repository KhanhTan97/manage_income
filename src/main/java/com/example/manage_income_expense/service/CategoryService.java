package com.example.manage_income_expense.service;

import com.example.manage_income_expense.entity.Category;
import com.example.manage_income_expense.projection.CategoryProjection;
import com.example.manage_income_expense.repository.CategoryRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class CategoryService {
    CategoryRepository categoryRepository;

    public List<CategoryProjection> get() {
        return categoryRepository.getAllCategory();
    }
}
