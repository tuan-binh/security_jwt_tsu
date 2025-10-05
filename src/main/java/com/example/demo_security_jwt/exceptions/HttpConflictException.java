package com.example.demo_security_jwt.exceptions;

public class HttpConflictException extends RuntimeException {
    public HttpConflictException(String message) {
        super(message);
    }
}
