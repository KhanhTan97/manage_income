package com.example.manage_income_expense.dto.request;

import com.example.manage_income_expense.enums.Role;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.sql.Timestamp;
import java.util.HashSet;
import java.util.Set;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequest {
    @NotNull(message = "Not Null")
    @NotEmpty(message = "Not Empty")
    @NotBlank(message = "Username field is not allowed to be blank")
    @Column(name = "username")
    String username;
    @Column(name = "fullname")
    String fullname;
    @Column(name = "email")
    String email;

    @NotNull(message = "Not Null")
    @NotEmpty(message = "Not Empty")
    @NotBlank(message = "Username field is not allowed to be blank")
    @Size(min = 5, message = "Password field is not allowed to be blank")
    @Column(name = "password")
    String password;

    @Builder.Default
    Set<Role> roles = new HashSet<>();
}
