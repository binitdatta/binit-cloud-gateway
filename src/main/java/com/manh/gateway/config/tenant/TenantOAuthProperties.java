package com.manh.gateway.config.tenant;


import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@ConfigurationProperties(prefix = "tenant.oauth2")
@Getter
@Setter
public class TenantOAuthProperties {
    private Map<String, String> tokenUri;
    private Map<String, String> clientId;
    private Map<String, String> clientSecret;
}
