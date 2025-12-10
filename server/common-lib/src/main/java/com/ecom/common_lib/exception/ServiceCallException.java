package com.ecom.common_lib.exception;

import org.springframework.http.HttpStatus;

/**
 * Exception thrown when a service call fails
 */
public class ServiceCallException extends BaseException {

    private static final String ERROR_CODE = "SERVICE_CALL_ERROR";

    public ServiceCallException(String message) {
        super(ERROR_CODE, message, HttpStatus.SERVICE_UNAVAILABLE);
    }

    public ServiceCallException(String service, String endpoint, Throwable cause) {
        super(
                ERROR_CODE,
                String.format("Failed to call service '%s' at endpoint '%s': %s",
                        service, endpoint, cause.getMessage()),
                HttpStatus.SERVICE_UNAVAILABLE
        );
        initCause(cause);
    }
}

