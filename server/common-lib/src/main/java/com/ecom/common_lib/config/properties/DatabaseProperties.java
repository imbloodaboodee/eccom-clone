package com.ecom.common_lib.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "app.database")
public class DatabaseProperties {
    private int maxPoolSize = 10;
    private int minPoolSize = 2;
    private long connectionTimeout = 30000;
    private boolean showSql = false;
    private String ddlAuto = "validate";
    private String defaultSchema = "public";
}
