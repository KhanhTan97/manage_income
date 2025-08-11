package com.example.manage_income_expense.controller;

import com.example.manage_income_expense.dto.request.ApiResponse;
import com.example.manage_income_expense.dto.request.AuthRequest;
import com.example.manage_income_expense.dto.request.IntrospectRequest;
import com.example.manage_income_expense.response.AuthResponse;
import com.example.manage_income_expense.response.InstropectResponse;
import com.example.manage_income_expense.service.AuthService;
import com.nimbusds.jose.JOSEException;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.ParseException;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthController {
    AuthService authService;

    @PostMapping("/token")
    ApiResponse<AuthResponse> authenticated(@RequestBody AuthRequest request) {
        var result = authService.authenticated(request);

        return ApiResponse.<AuthResponse>builder()
                .result(result)
                .code(HttpStatus.OK.value())
                .build();
    }

    @PostMapping("/introspect")
    ApiResponse<InstropectResponse> authenticate(@RequestBody IntrospectRequest request)
            throws ParseException, JOSEException {
        var result = authService.introspect(request);

        return ApiResponse.<InstropectResponse>builder()
                .result(result)
                .code(HttpStatus.OK.value())
                .build();
    }
}
