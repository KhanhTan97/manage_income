package com.example.manage_income_expense.repository;

import com.example.manage_income_expense.entity.Category;
import com.example.manage_income_expense.entity.Transaction;
import com.example.manage_income_expense.projection.CategoryProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    @Query(value = "/* dialect=postgresql */SELECT mc.id,mc.name,mc.type FROM manage_income.categories mc", nativeQuery = true)
    List<CategoryProjection> getAllCategory();
}
