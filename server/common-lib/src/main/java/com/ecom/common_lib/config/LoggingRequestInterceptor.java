package com.ecom.common_lib.config;

import lombok.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.*;
import org.springframework.util.StreamUtils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * Interceptor để log tất cả REST request/response
 * Response body có thể đọc nhiều lần nhờ BufferingClientHttpRequestFactory
 */
public class LoggingRequestInterceptor implements ClientHttpRequestInterceptor {

    private static final Logger log = LoggerFactory.getLogger(LoggingRequestInterceptor.class);
    private static final int MAX_BODY_LOG_SIZE = 1000; // Giới hạn kích thước body log

    @Override
    public ClientHttpResponse intercept(
            @NonNull HttpRequest request,
            byte @NonNull [] body,
            @NonNull ClientHttpRequestExecution execution
    ) throws IOException {

        logRequest(request, body);

        ClientHttpResponse response = execution.execute(request, body);

        logResponse(response);

        return response;
    }

    /**
     * Log thông tin request
     */
    private void logRequest(HttpRequest request, byte[] body) {
        if (!log.isDebugEnabled()) {
            return;
        }

        log.debug("\n=== REST Request ===");
        log.debug("Method: {}", request.getMethod());
        log.debug("URI: {}", request.getURI());
        log.debug("Headers: {}", request.getHeaders());

        if (body.length > 0) {
            String bodyString = new String(body, StandardCharsets.UTF_8);
            if (bodyString.length() > MAX_BODY_LOG_SIZE) {
                bodyString = bodyString.substring(0, MAX_BODY_LOG_SIZE) + "... (truncated)";
            }
            log.debug("Body: {}", bodyString);
        }
        log.debug("====================\n");
    }

    /**
     * Log thông tin response
     * Body có thể đọc nhiều lần nhờ BufferingClientHttpRequestFactory được set ở RestTemplateConfig
     */
    private void logResponse(ClientHttpResponse response) throws IOException {
        if (!log.isDebugEnabled()) {
            return;
        }

        log.debug("\n=== REST Response ===");
        log.debug("Status: {}", response.getStatusCode());
        log.debug("Headers: {}", response.getHeaders());

        // Đọc body - có thể đọc nhiều lần nhờ BufferingClientHttpRequestFactory
        String bodyString = StreamUtils.copyToString(response.getBody(), StandardCharsets.UTF_8);
        if (bodyString.length() > MAX_BODY_LOG_SIZE) {
            bodyString = bodyString.substring(0, MAX_BODY_LOG_SIZE) + "... (truncated)";
        }
        log.debug("Body: {}", bodyString);
        log.debug("=====================\n");
    }

}
