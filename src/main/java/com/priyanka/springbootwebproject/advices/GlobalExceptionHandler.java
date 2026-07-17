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
    public ResponseEntity<ApiResponse<?>> resourceNotFound(ResourceNotFound ex){
        ApiError apiError = ApiError
                .builder()
                .status(StatusCode.NOT_FOUND)
                .statusCode(StatusCode.NOT_FOUND.getCode())
                .message(ex.getMessage())
                .build();
        return buildErrorResponseEntity(apiError);
    }
    private ResponseEntity<ApiResponse<?>> buildErrorResponseEntity(ApiError apiError) {
        return new ResponseEntity<>(new ApiResponse<>(apiError), HttpStatus.NOT_FOUND);
    }
}
