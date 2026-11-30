package com.insurance.exception;

public class UnauthorizedAccessException extends SecurityException {

    private static final long serialVersionUID = 1L;

    public UnauthorizedAccessException(String message) {
        super(message);
    }
}