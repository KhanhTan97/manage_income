package com.example.manage_income_expense.mapper;

import com.example.manage_income_expense.dto.request.UserRequest;
import com.example.manage_income_expense.dto.request.UserUpdateRequest;
import com.example.manage_income_expense.entity.User;
import com.example.manage_income_expense.response.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserRequest request);

    void updateUser(@MappingTarget User user, UserUpdateRequest request);

    UserResponse toUserResponse (User user);
}
