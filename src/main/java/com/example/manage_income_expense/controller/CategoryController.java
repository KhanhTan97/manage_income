package com.example.manage_income_expense.controller;
import com.example.manage_income_expense.projection.CategoryProjection;
import com.example.manage_income_expense.service.CategoryService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class CategoryController {
    CategoryService categoryService;

    @GetMapping("/get")
    public List<CategoryProjection> getCategories() {
        return categoryService.get();
    }
}
