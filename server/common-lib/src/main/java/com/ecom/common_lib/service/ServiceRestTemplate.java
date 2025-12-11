package com.ecom.common_lib.service;

import com.ecom.common_lib.config.properties.ServiceUrlProperties;
import com.ecom.common_lib.exception.ServiceCallException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

/**
 * Service RestTemplate wrapper để gọi các service khác
 * Cung cấp error handling, logging và convenience methods
 */
public class ServiceRestTemplate {

    private static final Logger log = LoggerFactory.getLogger(ServiceRestTemplate.class);

    private final RestTemplate restTemplate;
    private final ServiceUrlProperties urlProperties;

    public ServiceRestTemplate(RestTemplate restTemplate, ServiceUrlProperties urlProperties) {
        this.restTemplate = restTemplate;
        this.urlProperties = urlProperties;
    }

    /**
     * Generic method để gọi service với đầy đủ parameters
     */
    public <T> T call(
            String service,
            String endpoint,
            HttpMethod method,
            Object body,
            String token,
            Class<T> responseType
    ) {
        String url = buildUrl(service, endpoint);
        HttpEntity<?> entity = new HttpEntity<>(body, buildHeaders(token));

        try {
            if (log.isTraceEnabled() && body != null) {
                log.trace("Req Body: {}", body);
            }
            log.debug("Calling service: {} {} {}", method, service, endpoint);

            ResponseEntity<T> response = restTemplate.exchange(url, method, entity, responseType);

            log.debug("Service call successful: {} - Status: {}", service, response.getStatusCode());
            return response.getBody();

        } catch (HttpStatusCodeException e) {
            if (e.getStatusCode().is4xxClientError()) {
                log.warn("Service call returned Client Error: {} {} - Status: {}, Body: {}",
                        method, url, e.getStatusCode(), truncate(e.getResponseBodyAsString()));
            } else {
                log.error("Service call returned Server Error: {} {} - Status: {}, Body: {}",
                        method, url, e.getStatusCode(), truncate(e.getResponseBodyAsString()));
            }
            throw new ServiceCallException(service, endpoint, e);

        } catch (ResourceAccessException e) {
            throw new ServiceCallException(service, endpoint, e);
        }
    }

    private String truncate(String content) {
        if (content == null) return "null";
        int maxLength = 1000;
        if (content.length() <= maxLength) return content;
        return content.substring(0, maxLength) + "...(truncated)";
    }

    /**
     * GET request without authentication
     */
    public <T> T get(String service, String endpoint, Class<T> responseType) {
        return call(service, endpoint, HttpMethod.GET, null, null, responseType);
    }

    /**
     * GET request with authentication token
     */
    public <T> T getAuth(String service, String endpoint, String token, Class<T> responseType) {
        return call(service, endpoint, HttpMethod.GET, null, token, responseType);
    }

    /**
     * POST request without authentication
     */
    public <T> T post(String service, String endpoint, Object body, Class<T> responseType) {
        return call(service, endpoint, HttpMethod.POST, body, null, responseType);
    }

    /**
     * POST request with authentication token
     */
    public <T> T postAuth(String service, String endpoint, Object body, String token, Class<T> responseType) {
        return call(service, endpoint, HttpMethod.POST, body, token, responseType);
    }

    /**
     * PUT request without authentication
     */
    public <T> T put(String service, String endpoint, Object body, Class<T> responseType) {
        return call(service, endpoint, HttpMethod.PUT, body, null, responseType);
    }

    /**
     * PUT request with authentication token
     */
    public <T> T putAuth(String service, String endpoint, Object body, String token, Class<T> responseType) {
        return call(service, endpoint, HttpMethod.PUT, body, token, responseType);
    }

    /**
     * DELETE request without authentication
     */
    public <T> T delete(String service, String endpoint, Class<T> responseType) {
        return call(service, endpoint, HttpMethod.DELETE, null, null, responseType);
    }

    /**
     * DELETE request with authentication token
     */
    public <T> T deleteAuth(String service, String endpoint, String token, Class<T> responseType) {
        return call(service, endpoint, HttpMethod.DELETE, null, token, responseType);
    }

    /**
     * Build HTTP headers với content type và optional Bearer token
     */
    private HttpHeaders buildHeaders(String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        if (token != null && !token.isBlank()) {
            headers.setBearerAuth(token);
        }
        return headers;
    }

    /**
     * Build full URL từ service name và endpoint
     */
    private String buildUrl(String service, String endpoint) {
        String baseUrl = urlProperties.getServiceUrl(service);
        if (!endpoint.startsWith("/")) {
            endpoint = "/" + endpoint;
        }
        return baseUrl + endpoint;
    }
}
