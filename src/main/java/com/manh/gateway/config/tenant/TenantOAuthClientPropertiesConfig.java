package com.manh.gateway.config.tenant;


import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TenantOAuthClientPropertiesConfig {

    @Bean
    @ConfigurationProperties(prefix = "tenant.oauth2")
    public TenantOAuthClientProperties tenantOAuthClientProperties() {
        return new TenantOAuthClientProperties();
    }
}

