package com.manh.gateway.config.tenant;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
@ConfigurationProperties(prefix = "spring.security.oauth2.client")
@Data
public class TenantOAuthClientProperties {


    private Map<String, Provider> provider;

    @Data
    public static class Provider {
        private String issuerUri;
    }
}

