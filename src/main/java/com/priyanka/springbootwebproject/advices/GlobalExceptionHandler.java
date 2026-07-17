package com.priyanka.springbootwebproject.advices;

import com.priyanka.springbootwebproject.enums.StatusCode;
import com.priyanka.springbootwebproject.exception.ResourceNotFound;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.NoSuchElementException;
import java.util.stream.StreamSupport;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFound.class)
    public ResponseEntity<ApiError> resourceNotFound(ResourceNotFound ex){
        ApiError apiError = ApiError
                .builder()
                .status(StatusCode.FAILED)
                .statusCode(StatusCode.FAILED.getCode())
                .message(ex.getMessage())
                .build();
        return new ResponseEntity<>(apiError, HttpStatus.valueOf(StatusCode.FAILED.getCode()));
    }
}
