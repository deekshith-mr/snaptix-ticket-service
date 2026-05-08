package com.ticketing.ticketservice.enums;


import org.springframework.http.HttpStatus;

public enum ApiResponseMessage {

    USER_CREATED_SUCCESS("User created successfully", HttpStatus.CREATED),
    TICKET_CREATED_SUCCESS("Ticket created successfully", HttpStatus.CREATED),
    TICKET_DELETED_SUCCESS("Ticket Deleted successfully", HttpStatus.NO_CONTENT),
    FETCH_SUCCESS("Data fetched successfully", HttpStatus.OK),
    REGISTRATION_FAILED("Failed to create the new user", HttpStatus.BAD_REQUEST),
    LOGIN_SUCCESSFUL("Login Successful", HttpStatus.OK),
    LOGOUT_SUCCESSFUL("Logout Successful", HttpStatus.OK),
    LOGOUT_FAILED("Logout Failed", HttpStatus.UNAUTHORIZED),
    USER_AUTHENTICATED_SUCCESSFUL("User Authenticated Successfully", HttpStatus.OK),
    LOGIN_FAILED("Login failed", HttpStatus.UNAUTHORIZED),
    USER_NOT_FOUND("User not found", HttpStatus.NOT_FOUND),
    EMAIL_ALREADY_EXIST("Email Already Exist", HttpStatus.CONFLICT),
    STATUS_UPSERT_FAILED("Failed to upsert the status", HttpStatus.BAD_REQUEST),
    STATUS_DELETED("Status deleted", HttpStatus.OK),
    ID_NOT_FOUND("ID not found", HttpStatus.NOT_FOUND),
    DELETE_FAILED("Failed to delete",HttpStatus.BAD_REQUEST),
    INVALID_REQUEST("Invalid request", HttpStatus.BAD_REQUEST),
    SERVER_ERROR("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR),
    TICKET_NOT_FOUND("Ticket not found", HttpStatus.NOT_FOUND),
    PROJECT_NOT_FOUND("Project not found", HttpStatus.NOT_FOUND),
    PROJECT_CREATED("Project Created", HttpStatus.OK);

    private final String message;
    private final HttpStatus status;

    ApiResponseMessage(String message, HttpStatus status) {
        this.message = message;
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
