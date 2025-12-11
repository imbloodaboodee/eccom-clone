package com.ecom.common_lib.config;

import com.ecom.common_lib.config.properties.ServiceUrlProperties;
import com.ecom.common_lib.service.ServiceRestTemplate;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.BufferingClientHttpRequestFactory;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import java.util.List;

/**
 * Configuration cho RestTemplate
 * Cấu hình timeout, buffering và logging interceptor
 */
@Configuration
public class RestTemplateConfig {

    private final ServiceUrlProperties serviceUrlProperties;

    public RestTemplateConfig(ServiceUrlProperties serviceUrlProperties) {
        this.serviceUrlProperties = serviceUrlProperties;
    }

    @Bean
    @ConditionalOnMissingBean
    public RestTemplate restTemplate() {
        // Tạo request factory với timeout configuration
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(serviceUrlProperties.getConnectTimeout());
        requestFactory.setReadTimeout(serviceUrlProperties.getReadTimeout());

        RestTemplate restTemplate = new RestTemplate();

        // Buffering request factory để có thể đọc response body nhiều lần
        restTemplate.setRequestFactory(
                new BufferingClientHttpRequestFactory(requestFactory)
        );

        // Interceptor để log request/response
        restTemplate.setInterceptors(List.of(new LoggingRequestInterceptor()));

        return restTemplate;
    }


    @Bean
    @ConditionalOnMissingBean
    public ServiceRestTemplate serviceRestTemplate(
            RestTemplate restTemplate,
            ServiceUrlProperties serviceUrlProperties
    ) {
        return new ServiceRestTemplate(restTemplate, serviceUrlProperties);
    }

}