package com.manh.gateway.config.tenant;


import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@ConfigurationProperties(prefix = "tenant.oauth2")
public class TenantOAuthTokenUriProperties {
    private Map<String, String> tokenUri;

    public Map<String, String> getTokenUri() {
        return tokenUri;
    }

    public void setTokenUri(Map<String, String> tokenUri) {
        this.tokenUri = tokenUri;
    }
}

