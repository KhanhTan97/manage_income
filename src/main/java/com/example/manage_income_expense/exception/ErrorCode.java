package com.example.manage_income_expense.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@Getter
public enum ErrorCode {
    USER_NOT_FOUND(1000,"User not found", HttpStatus.NOT_FOUND),
    USER_EXISTS(1001,"User already exists", HttpStatus.BAD_REQUEST),
    UNAUTHENTICATED(1002,"Unauthenticated", HttpStatus.UNAUTHORIZED),
    USER_EMAIL_EXISTED(1003,"Email already exists", HttpStatus.BAD_REQUEST),
    FORBIDDEN(1004,"Not permission", HttpStatus.FORBIDDEN)
    ;
    private int code;
    private String message;
    HttpStatusCode statusCode;

    ErrorCode(int code, String message, HttpStatusCode statusCode){
        this.code=code;
        this.message=message;
        this.statusCode=statusCode;
    }
}
