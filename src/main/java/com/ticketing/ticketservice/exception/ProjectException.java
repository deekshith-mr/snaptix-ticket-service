package com.ticketing.ticketservice.exception;


import org.springframework.http.HttpStatus;

public class ProjectException extends RuntimeException{
    private String message = null;
    private final HttpStatus statusCode;

    public ProjectException(String message, HttpStatus statusCode){
        this.message = message;
        this.statusCode =  statusCode;
    }
    @Override
    public String getMessage(){
        return message;
    }
    public HttpStatus getStatusCode(){
        return statusCode;
    }

}
