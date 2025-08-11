package com.example.manage_income_expense.service;

import com.example.manage_income_expense.dto.request.UserRequest;
import com.example.manage_income_expense.dto.request.UserUpdateRequest;
import com.example.manage_income_expense.entity.User;
import com.example.manage_income_expense.enums.Role;
import com.example.manage_income_expense.exception.AppException;
import com.example.manage_income_expense.exception.ErrorCode;
import com.example.manage_income_expense.mapper.UserMapper;
import com.example.manage_income_expense.projection.UserProjection;
import com.example.manage_income_expense.repository.UserRepository;
import com.example.manage_income_expense.response.UserResponse;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@Slf4j
public class UserService {
    UserRepository userRepository;
    UserMapper userMapper;
    PasswordEncoder passwordEncoder;

    public User post(UserRequest userRequest) {
        if(userRepository.existsByUsername(userRequest.getUsername()))
            throw new AppException(ErrorCode.USER_EXISTS);
        if(userRepository.existsByEmail(userRequest.getEmail()))
            throw new AppException(ErrorCode.USER_EMAIL_EXISTED);

        User user = userMapper.toUser(userRequest);

        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));

        user.setRoles(Set.of(Role.USER));

        return userRepository.save(user);
    }

    @PreAuthorize("hasRole('ADMIN')")
    public List<UserProjection> get() {
        log.info("In method get users");

        return userRepository.getAllUsers();
    }

    @PostAuthorize("returnObject.username == authentication.name")
    public UserResponse getUser(Long id) {
        return userMapper.toUserResponse(userRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND)));
    }

    public UserResponse getInfo() {
        var context = SecurityContextHolder.getContext();
        String name = context.getAuthentication().getName();

        User user = userRepository.findByUsername(name).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        return userMapper.toUserResponse(user);
    }

    public User updateToUser(Long id, UserUpdateRequest request) {
        User user = userRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
        if(userRepository.existsByEmail(request.getEmail()))
            throw new AppException(ErrorCode.USER_EMAIL_EXISTED);


        userMapper.updateUser(user, request);

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Set.of(Role.USER));

       return userRepository.save(user);

    }

    public void deleteById(Long id) {
        userRepository.deleteUserById(id);
    }
}
