package com.example.manage_income_expense.projection;

import com.example.manage_income_expense.enums.Role;

import java.sql.Timestamp;
import java.util.Set;

public interface UserProjection {
    Long getId();
    String getUsername();
    String getFullname();
    String getEmail();
    String getPassword();
    Timestamp getCreatedAt();
    Set<Role> getRoles();
}
