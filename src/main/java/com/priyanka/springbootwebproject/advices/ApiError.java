package com.priyanka.springbootwebproject.advices;

import com.priyanka.springbootwebproject.enums.StatusCode;
import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;

@Data
@Builder
public class ApiError {
    private StatusCode status;
    private int statusCode;
    private String message;
}
