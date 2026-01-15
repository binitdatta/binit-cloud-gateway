//package com.manh.config;
//
//import org.springframework.boot.context.properties.ConfigurationProperties;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@ConfigurationProperties(prefix = "security.oauth2")
//public class MultiTenantOAuth2Properties {
//
//    private Map<String, TenantRegistration> tenants = new HashMap<>();
//
//    public Map<String, TenantRegistration> getTenants() {
//        return tenants;
//    }
//
//    public void setTenants(Map<String, TenantRegistration> tenants) {
//        this.tenants = tenants;
//    }
//
//    public static class TenantRegistration {
//        private String clientId;
//        private String clientSecret;
//        private String scope;
//        private String issuerUri;
//
//        public String getClientId() {
//            return clientId;
//        }
//
//        public void setClientId(String clientId) {
//            this.clientId = clientId;
//        }
//
//        public String getClientSecret() {
//            return clientSecret;
//        }
//
//        public void setClientSecret(String clientSecret) {
//            this.clientSecret = clientSecret;
//        }
//
//        public String getScope() {
//            return scope;
//        }
//
//        public void setScope(String scope) {
//            this.scope = scope;
//        }
//
//        public String getIssuerUri() {
//            return issuerUri;
//        }
//
//        public void setIssuerUri(String issuerUri) {
//            this.issuerUri = issuerUri;
//        }
//    }
//}
//
