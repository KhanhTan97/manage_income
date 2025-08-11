package com.example.manage_income_expense.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "budgets", schema = "manage_income")
@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Budget {
    @EmbeddedId
    CompositeId compositeId;

    @ManyToOne
    @MapsId("userId")
    @JoinColumn(name = "user_id")
    User user;

    @ManyToOne
    @MapsId("categoryId")
    @JoinColumn(name = "category_id")
    Category category;

    @Column(name = "amount")
    String amount;
    @Column(name = "month")
    LocalDate month;
    @Column(name = "year")
    LocalDate year;
    @Column(name = "created_at")
    LocalDate createdAt;
}
