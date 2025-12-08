package com.ecom.common_lib.constants;

public class ValidationMessage {
    private ValidationMessage() {
    }

    // Validation chung
    public static final String FIELD_REQUIRED = "field.required";
    public static final String INVALID_FORMAT = "field.invalid.format";
    public static final String VALUE_TOO_LONG = "field.value.too.long";

    // Auth
    public static final String UNAUTHORIZED = "auth.unauthorized";
    public static final String FORBIDDEN = "auth.forbidden";
    public static final String INVALID_TOKEN = "auth.invalid.token";
    public static final String EXPIRED_TOKEN = "auth.expired.token";

    // Header / Trace
    public static final String TRACE_ID_MISSING = "trace.id.missing";
    public static final String REQUEST_ID_MISSING = "request.id.missing";

    // System / Server errors
    public static final String INTERNAL_ERROR = "internal.error";
    public static final String SERVICE_UNAVAILABLE = "service.unavailable";
    public static final String DATABASE_ERROR = "database.error";

    // Shared operation messages
    public static final String RESOURCE_NOT_FOUND = "resource.not.found";
    public static final String OPERATION_FAILED = "operation.failed";
    public static final String OPERATION_SUCCESS = "operation.success";
}

