package com.insurance.exception;

public class BusinessException extends IllegalStateException {

    private static final long serialVersionUID = 1L;

    public BusinessException(String message) {
        super(message);
    }
}