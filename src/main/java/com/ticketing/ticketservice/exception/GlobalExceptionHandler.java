package com.ticketing.ticketservice.exception;

import com.ticketing.ticketservice.model.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UserException.class)
    public ResponseEntity<ApiResponse<Object>> userException(UserException ex){
        ApiResponse<Object> apiResponse = new ApiResponse<>(false , ex.getMessage(), ex.getStatusCode());
        return new ResponseEntity<>(apiResponse, ex.getStatusCode());
    }
    @ExceptionHandler(ProjectException.class)
    public ResponseEntity<ApiResponse<Object>> projectException(ProjectException ex){
        ApiResponse<Object> apiResponse = new ApiResponse<>(false , ex.getMessage(), ex.getStatusCode());
        return new ResponseEntity<>(apiResponse, ex.getStatusCode());
    }
}
