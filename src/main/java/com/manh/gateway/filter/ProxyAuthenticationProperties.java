package com.manh.gateway.filter;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@ConfigurationProperties(prefix = "proxy")
@Data
public class ProxyAuthenticationProperties {
    private Map<String, Route> routes;

    @Data
    public static class Route {
        private String id;
        private Scheme scheme;

        public enum Scheme {
            OAUTH2, NONE;

            public boolean matches(String input) {
                return this.name().equalsIgnoreCase(input);
            }
        }
    }
}

