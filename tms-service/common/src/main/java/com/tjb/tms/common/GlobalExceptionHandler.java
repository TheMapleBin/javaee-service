package com.tjb.tms.common;

import jakarta.validation.ConstraintViolationException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

/**
 * @author tjb
 * @since 2026-05-14
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler({IllegalArgumentException.class, IllegalStateException.class})
    public ApiResponse<Void> business(Exception exception) {
        return ApiResponse.failure(exception.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ApiResponse<Void> validation(MethodArgumentNotValidException exception) {
        String message = exception.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getDefaultMessage() == null ? error.getField() + " is invalid" : error.getDefaultMessage())
                .collect(Collectors.joining(", "));
        return ApiResponse.failure(message);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ApiResponse<Void> constraint(ConstraintViolationException exception) {
        return ApiResponse.failure(exception.getMessage());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ApiResponse<Void> unreadable(HttpMessageNotReadableException exception) {
        return ApiResponse.failure("请求体格式不正确");
    }

    @ExceptionHandler(Exception.class)
    public ApiResponse<Void> server(Exception exception) {
        return ApiResponse.failure(exception.getMessage() == null ? "服务异常" : exception.getMessage());
    }
}