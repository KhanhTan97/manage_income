package com.example.manage_income_expense.controller;

import com.example.manage_income_expense.dto.request.ApiResponse;
import com.example.manage_income_expense.dto.request.UserRequest;
import com.example.manage_income_expense.dto.request.UserUpdateRequest;
import com.example.manage_income_expense.entity.User;
import com.example.manage_income_expense.projection.UserProjection;
import com.example.manage_income_expense.response.UserResponse;
import com.example.manage_income_expense.service.UserService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class UserController {
    UserService userService;

    @PostMapping("/post")
    public User post(@Valid @RequestBody UserRequest userRequest) {
        return userService.post(userRequest);
    }

    @GetMapping("/get")
    public List<UserProjection> get() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        log.info("Username:{}", authentication.getName());
        authentication.getAuthorities().forEach(grantedAuthority -> log.info("Authority:{}", grantedAuthority.getAuthority()));

        return userService.get();
    }

    @GetMapping("/{id}")
    public UserResponse getUser(@PathVariable Long id) {
        return userService.getUser(id);
    }

    @GetMapping("/info")
    public ApiResponse<UserResponse> getInfo() {
        return ApiResponse.<UserResponse>builder()
                .result(userService.getInfo())
                .build();
    }

    @DeleteMapping("/{id}")
    String deleteById(@PathVariable Long id) {
        userService.deleteById(id);
        return "Deleted User";
    }

    @PutMapping("/{id}")
    public User put(@PathVariable Long id, @RequestBody UserUpdateRequest request) {
            return userService.updateToUser(id, request);
    }
}
