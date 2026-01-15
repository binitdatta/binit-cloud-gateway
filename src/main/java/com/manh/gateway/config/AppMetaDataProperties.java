package com.manh.gateway.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@ConfigurationProperties(prefix = "path")
public class AppMetaDataProperties {

    private Map<String, String> uiContextPath;

    public Map<String, String> getUiContextPath() {
        return uiContextPath;
    }

    public void setUiContextPath(Map<String, String> uiContextPath) {
        this.uiContextPath = uiContextPath;
    }
}
