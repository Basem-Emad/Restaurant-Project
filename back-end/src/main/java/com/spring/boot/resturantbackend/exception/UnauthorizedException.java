package com.spring.boot.resturantbackend.exception;

public class UnauthorizedException extends AppException {
    public UnauthorizedException(String message) {
        super(message);
    }
}
