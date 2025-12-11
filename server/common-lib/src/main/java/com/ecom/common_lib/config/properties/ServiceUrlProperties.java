package com.ecom.common_lib.config.properties;

import jakarta.annotation.PostConstruct;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

import java.util.HashMap;
import java.util.Map;

/**
 * Configuration properties cho service URLs và timeout
 *
 * Example configuration:
 * <pre>
 * ecom:
 *   services:
 *     urls:
 *       auth-service: http://localhost:8082
 *       user-service: http://localhost:8083
 *     default-url: http://localhost:8080
 *     connect-timeout: 5000
 *     read-timeout: 30000
 * </pre>
 */
@Getter
@Setter
@Component
@Validated
@ConfigurationProperties(prefix = "ecom.services")
public class ServiceUrlProperties {

    private static final Logger log = LoggerFactory.getLogger(ServiceUrlProperties.class);

    /**
     * Map of service names to their base URLs
     */
    private Map<String, String> urls = new HashMap<>();

    /**
     * Default URL to use when service is not found in the mapping
     */
    @NotBlank
    private String defaultUrl = "http://localhost:8080";

    /**
     * Connection timeout in milliseconds (default: 5 seconds)
     */
    private int connectTimeout = 5000;

    /**
     * Read timeout in milliseconds (default: 30 seconds)
     */
    private int readTimeout = 30000;

    /**
     * Validate URLs after properties are loaded
     */
    @PostConstruct
    public void validateUrls() {
        if (urls.isEmpty()) {
            log.warn("No service URLs configured. Using default URL: {}", defaultUrl);
        }

        urls.forEach((service, url) -> {
            if (url == null || url.isBlank()) {
                throw new IllegalArgumentException(
                        String.format("URL for service '%s' cannot be null or blank", service)
                );
            }
            log.info("Service URL configured: {} -> {}", service, url);
        });

        log.info("RestTemplate timeout configuration - Connect: {}ms, Read: {}ms",
                connectTimeout, readTimeout);
    }

    /**
     * Get URL for a specific service
     *
     * @param serviceName the name of the service
     * @return the configured URL or default URL if not found
     */
    public String getServiceUrl(String serviceName) {
        String url = urls.getOrDefault(serviceName, defaultUrl);
        if (url.equals(defaultUrl)) {
            log.warn("Service '{}' not found in configuration, using default URL: {}",
                    serviceName, defaultUrl);
        }
        return url;
    }
}
