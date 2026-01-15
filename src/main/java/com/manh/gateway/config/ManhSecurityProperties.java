package com.manh.gateway.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import java.util.*;
@Component
@ConfigurationProperties(prefix = "manh.security")
public class ManhSecurityProperties {

    private Admin admin = new Admin(); // << this is what should be used
    private OAuthProperties oauth2 = new OAuthProperties();

    public Admin getAdmin() {
        return admin;
    }

    public void setAdmin(Admin admin) {
        this.admin = admin;
    }

    public OAuthProperties getOauth2() {
        return oauth2;
    }

    public void setOauth2(OAuthProperties oauth2) {
        this.oauth2 = oauth2;
    }

    public static class Admin {
        private Map<String, String> username = new HashMap<>();
        private Map<String, String> password = new HashMap<>();

        public Map<String, String> getUsername() {
            return username;
        }

        public void setUsername(Map<String, String> username) {
            this.username = username;
        }

        public Map<String, String> getPassword() {
            return password;
        }

        public void setPassword(Map<String, String> password) {
            this.password = password;
        }
    }

    public static class OAuthProperties {
        private Map<String, String> clientId = new HashMap<>();
        private Map<String, String> clientSecret = new HashMap<>();
        private Map<String, String> tokenUri = new HashMap<>();

        public Map<String, String> getClientId() {
            return clientId;
        }

        public void setClientId(Map<String, String> clientId) {
            this.clientId = clientId;
        }

        public Map<String, String> getClientSecret() {
            return clientSecret;
        }

        public void setClientSecret(Map<String, String> clientSecret) {
            this.clientSecret = clientSecret;
        }

        public Map<String, String> getTokenUri() {
            return tokenUri;
        }

        public void setTokenUri(Map<String, String> tokenUri) {
            this.tokenUri = tokenUri;
        }
    }
}
