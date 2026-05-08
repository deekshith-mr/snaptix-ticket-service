package com.ticketing.ticketservice.model;


import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.http.HttpStatus;
@JsonInclude(JsonInclude.Include.NON_NULL)  // To avoid the nullfied value, It will serialize the null values to avoid that
public class ApiResponse<T> {

    private boolean success;
    private String message;
    private T data;
    private HttpStatus statusCode;
    private LocalDateTime timestamp;
    private Integer currentPage;
    private Integer pageSize;
    private Integer totalPages;
    private Long totalElements;

    //Success Response
    public ApiResponse(boolean success, String message, T data, HttpStatus statusCode) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.statusCode = statusCode;
        this.timestamp = LocalDateTime.now();
    }

    //Failure Response
    public ApiResponse(boolean success, String message, HttpStatus statusCode) {
        this.success = success;
        this.message = message;
        this.data = null;
        this.statusCode = statusCode;
        this.timestamp = LocalDateTime.now();
    }
    //Paginated Response
    public ApiResponse(boolean success, String message, T data, HttpStatus statusCode,
                       int currentPage, int pageSize, int totalPages, long totalElements) {
        this(success, message, data, statusCode);
        this.currentPage = currentPage;
        this.pageSize = pageSize;
        this.totalPages = totalPages;
        this.totalElements = totalElements;
    }

    // Getters
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public T getData() { return data; }
    public HttpStatus getStatusCode() { return statusCode; }
    public LocalDateTime getTimestamp() { return timestamp; }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setData(T data) {
        this.data = data;
    }

    public void setStatusCode(HttpStatus statusCode) {
        this.statusCode = statusCode;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Integer getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Integer getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(Integer totalPages) {
        this.totalPages = totalPages;
    }

    public Long getTotalElements() {
        return totalElements;
    }

    public void setTotalElements(Long totalElements) {
        this.totalElements = totalElements;
    }
}
