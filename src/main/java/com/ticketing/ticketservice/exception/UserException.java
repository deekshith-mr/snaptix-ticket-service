package com.ticketing.ticketservice.exception;

import org.apache.catalina.User;
import org.springframework.http.HttpStatus;

public class UserException extends RuntimeException{
    private String message = null;
    private final HttpStatus statusCode;

    public UserException(String message, HttpStatus statusCode){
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