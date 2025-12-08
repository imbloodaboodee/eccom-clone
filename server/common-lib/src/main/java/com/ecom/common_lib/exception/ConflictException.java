package com.ecom.common_lib.exception;

import org.springframework.http.HttpStatus;

public class ConflictException extends BaseException {
    public ConflictException(String message) {
        super("CONFLICT_ERROR", message, HttpStatus.CONFLICT);
    }
}
