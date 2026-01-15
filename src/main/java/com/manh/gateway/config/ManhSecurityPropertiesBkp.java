//package com.manh.gateway.config;
//
///*
// * Copyright &#169; 2021 Manhattan Associates, Inc. All Rights Reserved.
// *
// * Confidential, Proprietary and Trade Secrets Notice
// *
// * Use of this software is governed by a license agreement. This software
// * contains confidential, proprietary and trade secret information of
// * Manhattan Associates, Inc. and is protected under United States and
// * international copyright and other intellectual property laws. Use, disclosure,
// * reproduction, modification, distribution, or storage in a retrieval system in
// * any form or by any means is prohibited without the prior express written
// * permission of Manhattan Associates, Inc.
// *
// * Manhattan Associates, Inc.
// * 2300 Windy Ridge Parkway, 10th Floor
// * Atlanta, GA 30339 USA
// */
//
//import org.springframework.boot.context.properties.ConfigurationProperties;
//import org.springframework.stereotype.Component;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//@Component
//@ConfigurationProperties(prefix = "manh.security")
//public class ManhSecurityPropertiesBkp
//{
//
//    private Map<String, String> adminUsername = new HashMap<>();
//    private Map<String, String> adminPassword = new HashMap<>();
//
//    private String admin;
//
//    private String keycloakAdmin;
//
//    private String jwtSecret;
//
//    private Integer inactiveOauthkeyValiditySeconds;
//
//    private Integer rotateOauthkeyDelaySeconds;
//
//    private Integer deleteInactiveOauthkeysScheduleSeconds;
//
//    private Ssl ssl = new Ssl();
//
//    private Login login = new Login();
//
//    private Cors cors = new Cors();
//
//    private Zuul zuul = new Zuul();
//
//    private Saml saml = new Saml();
//
//    private OAuthProperties oauth2 = new OAuthProperties();
//
//    private String samesiteExcludes;
//
////    public String getAdmin()
////    {
////        return admin;
////    }
//
//    public void setAdmin(String admin)
//    {
//        this.admin = admin;
//    }
//
//    public String getKeycloakAdmin()
//    {
//        return keycloakAdmin;
//    }
//
//    public void setKeycloakAdmin(String keycloakAdmin)
//    {
//        this.keycloakAdmin = keycloakAdmin;
//    }
//
//    public String getJwtSecret()
//    {
//        return jwtSecret;
//    }
//
//    public void setJwtSecret(String jwtSecret)
//    {
//        this.jwtSecret = jwtSecret;
//    }
//
//    public OAuthProperties getOauth2()
//    {
//        return oauth2;
//    }
//
//    public void setOauth2(OAuthProperties oauth2)
//    {
//        this.oauth2 = oauth2;
//    }
//
//    public Ssl getSsl()
//    {
//        return ssl;
//    }
//
//    public void setSsl(Ssl ssl)
//    {
//        this.ssl = ssl;
//    }
//
//    public Login getLogin()
//    {
//        return login;
//    }
//
//    public void setLogin(Login login)
//    {
//        this.login = login;
//    }
//
//    public Saml getSaml()
//    {
//        return saml;
//    }
//
//    public void setSaml(Saml saml)
//    {
//        this.saml = saml;
//    }
//
//    public Cors getCors()
//    {
//        return cors;
//    }
//
//    public void setCors(Cors cors)
//    {
//        this.cors = cors;
//    }
//
//    public Zuul getZuul()
//    {
//        return zuul;
//    }
//
//    public void setZuul(Zuul zuul)
//    {
//        this.zuul = zuul;
//    }
//
//    public Integer getInactiveOauthkeyValiditySeconds()
//    {
//        return inactiveOauthkeyValiditySeconds;
//    }
//
//    public void setInactiveOauthkeyValiditySeconds(Integer inactiveOauthkeyValiditySeconds)
//    {
//        this.inactiveOauthkeyValiditySeconds = inactiveOauthkeyValiditySeconds;
//    }
//
//    public Integer getRotateOauthkeyDelaySeconds()
//    {
//        return rotateOauthkeyDelaySeconds;
//    }
//
//    public void setRotateOauthkeyDelaySeconds(Integer rotateOauthkeyDelaySeconds)
//    {
//        this.rotateOauthkeyDelaySeconds = rotateOauthkeyDelaySeconds;
//    }
//
//    public Integer getDeleteInactiveOauthkeysScheduleSeconds()
//    {
//        return deleteInactiveOauthkeysScheduleSeconds;
//    }
//
//    public void setDeleteInactiveOauthkeysScheduleSeconds(Integer deleteInactiveOauthkeysScheduleSeconds)
//    {
//        this.deleteInactiveOauthkeysScheduleSeconds = deleteInactiveOauthkeysScheduleSeconds;
//    }
//
//    public Admin getAdmin() {
//    }
//
//    public static class Ssl
//    {
//        public boolean isUseHsts()
//        {
//            return useHsts;
//        }
//
//        public void setUseHsts(boolean useHsts)
//        {
//            this.useHsts = useHsts;
//        }
//
//        boolean useHsts = true;
//    }
//
//    public static class Saml
//    {
//        private String metadata;
//
//        private String metadataUrl;
//
//        private String defaultLocaleId;
//
//        private String keystore;
//
//        private String keystorePassword;
//
//        private String keystoreAlias;
//
//        private String entityId;
//
//        private boolean jitEnabled;
//
//        private boolean principalNameId;
//
//        private String principalAttribute;
//
//        private String logoutUrl;
//
//        private Boolean forceAuthN;
//
//        private String relayState;
//
//        public boolean isJitEnabled()
//        {
//            return jitEnabled;
//        }
//
//        public void setJitEnabled(boolean jitEnabled)
//        {
//            this.jitEnabled = jitEnabled;
//        }
//
//        public String getEntityId()
//        {
//            return entityId;
//        }
//
//        public void setEntityId(String entityId)
//        {
//            this.entityId = entityId;
//        }
//
//        public String getMetadata()
//        {
//            return metadata;
//        }
//
//        public void setMetadata(String metadata)
//        {
//            this.metadata = metadata;
//        }
//
//        public String getDefaultLocaleId()
//        {
//            return defaultLocaleId;
//        }
//
//        public void setDefaultLocaleId(String defaultLocaleId)
//        {
//            this.defaultLocaleId = defaultLocaleId;
//        }
//
//        public String getKeystore()
//        {
//            return keystore;
//        }
//
//        public void setKeystore(String keystore)
//        {
//            this.keystore = keystore;
//        }
//
//        public String getKeystorePassword()
//        {
//            return keystorePassword;
//        }
//
//        public void setKeystorePassword(String keystorePassword)
//        {
//            this.keystorePassword = keystorePassword;
//        }
//
//        public String getKeystoreAlias()
//        {
//            return keystoreAlias;
//        }
//
//        public void setKeystoreAlias(String keystoreAlias)
//        {
//            this.keystoreAlias = keystoreAlias;
//        }
//
//        public String getMetadataUrl()
//        {
//            return metadataUrl;
//        }
//
//        public void setMetadataUrl(String metadataUrl)
//        {
//            this.metadataUrl = metadataUrl;
//        }
//
//        public boolean isPrincipalNameId()
//        {
//            return principalNameId;
//        }
//
//        public void setPrincipalNameId(boolean principalNameId)
//        {
//            this.principalNameId = principalNameId;
//        }
//
//        public String getPrincipalAttribute()
//        {
//            return principalAttribute;
//        }
//
//        public void setPrincipalAttribute(String principalAttribute)
//        {
//            this.principalAttribute = principalAttribute;
//        }
//
//        public String getLogoutUrl()
//        {
//            return logoutUrl;
//        }
//
//        public void setLogoutUrl(String logoutUrl)
//        {
//            this.logoutUrl = logoutUrl;
//        }
//
//        public Boolean getForceAuthN()
//        {
//            return forceAuthN;
//        }
//
//        public void setForceAuthN(Boolean forceAuthN)
//        {
//            this.forceAuthN = forceAuthN;
//        }
//
//        public String getRelayState()
//        {
//            return relayState;
//        }
//
//        public void setRelayState(String relayState)
//        {
//            this.relayState = relayState;
//        }
//
//    }
//
//    public static class Login
//    {
//        private Boolean logoutCsrfDisabled = false;
//
//        private Boolean capturePin;
//
//        private Hook hook = new Hook();
//
//        public Boolean isLogoutCsrfDisabled()
//        {
//            return logoutCsrfDisabled;
//        }
//
//        public void setLogoutCsrfDisabled(Boolean logoutCsrfDisabled)
//        {
//            this.logoutCsrfDisabled = logoutCsrfDisabled;
//        }
//
//        public Hook getHook()
//        {
//            return hook;
//        }
//
//        public void setHook(Hook hook)
//        {
//            this.hook = hook;
//        }
//
//        public enum OpenidLoginType
//        {
//            AZUREAD("AZUREAD"),
//            PINGUSERINFO("PINGUSERINFO"),
//            PINGJWT("PINGJWT");
//            private String loginType;
//
//            private OpenidLoginType(String loginType)
//            {
//                this.loginType = loginType;
//            }
//
//            public boolean equalsName(String loginType)
//            {
//                return this.loginType.equalsIgnoreCase(loginType);
//            }
//
//            @Override
//            public String toString()
//            {
//                return loginType;
//            }
//        }
//
//        public enum LoginIdentityType
//        {
//            DATABASE("DATABASE"),
//            MIXED("MIXED"),
//            EXTERNAL("EXTERNAL");
//            private String identityType;
//
//            private LoginIdentityType(String identityType)
//            {
//                this.identityType = identityType;
//            }
//
//            public boolean equalsName(String identityType)
//            {
//                return this.identityType.equalsIgnoreCase(identityType);
//            }
//
//            @Override
//            public String toString()
//            {
//                return identityType;
//            }
//        }
//
//        boolean openidLoginMode = false;
//
//        boolean samlLoginMode = false;
//
//        boolean ssoLink = false;
//
//        OpenidLoginType openidLoginType = OpenidLoginType.AZUREAD;
//
//        LoginIdentityType loginIdentityType = LoginIdentityType.DATABASE;
//
//        String openidLogoutUri;
//
//        boolean azureLoginMode;
//
//        private String sfdcSecret;
//
//        private boolean sfdcAuth;
//
//        public boolean isSsoLink()
//        {
//            return ssoLink;
//        }
//
//        public void setSsoLink(boolean ssoLink)
//        {
//            this.ssoLink = ssoLink;
//        }
//
//        public LoginIdentityType getIdentityType()
//        {
//            return loginIdentityType;
//        }
//
//        public void setIdentityType(String sLoginIdentityType)
//        {
//            this.loginIdentityType = LoginIdentityType.valueOf(sLoginIdentityType.toUpperCase());
//        }
//
//        public String getOpenidLogoutUri()
//        {
//            return openidLogoutUri;
//        }
//
//        public void setOpenidLogoutUri(String openidLogoutUri)
//        {
//            this.openidLogoutUri = openidLogoutUri;
//        }
//
//        public void setOpenidLoginMode(boolean openidLoginMode)
//        {
//            this.openidLoginMode = openidLoginMode;
//        }
//
//        public boolean isOpenidLoginMode()
//        {
//            return openidLoginMode;
//        }
//
//        public void setAzureLoginMode(boolean azureLoginMode)
//        {
//            this.azureLoginMode = azureLoginMode;
//            if (azureLoginMode)
//            {
//                this.openidLoginMode = true;
//                this.openidLoginType = OpenidLoginType.AZUREAD;
//            }
//            else
//            {
//                this.openidLoginMode = false;
//                this.openidLoginType = OpenidLoginType.AZUREAD;
//            }
//        }
//
//        public boolean isSamlLoginMode()
//        {
//            return samlLoginMode;
//        }
//
//        public void setSamlLoginMode(boolean samlLoginMode)
//        {
//            this.samlLoginMode = samlLoginMode;
//        }
//
//        public void setOpenidLoginType(String openidLoginType)
//        {
//            if (OpenidLoginType.AZUREAD.equalsName(openidLoginType))
//                this.openidLoginType = OpenidLoginType.AZUREAD;
//            else if (OpenidLoginType.PINGUSERINFO.equalsName(openidLoginType))
//                this.openidLoginType = OpenidLoginType.PINGUSERINFO;
//            else if (OpenidLoginType.PINGJWT.equalsName(openidLoginType))
//                this.openidLoginType = OpenidLoginType.PINGJWT;
//        }
//
//        public OpenidLoginType getOpenidLoginType()
//        {
//            return openidLoginType;
//        }
//
//        public Boolean isCapturePin()
//        {
//            return capturePin;
//        }
//
//        public void setCapturePin(Boolean capturePin)
//        {
//            this.capturePin = capturePin;
//        }
//
//        public String getSfdcSecret()
//        {
//            return this.sfdcSecret;
//        }
//
//        public void setSfdcSecret(String sfdcSecret)
//        {
//            this.sfdcSecret = sfdcSecret;
//        }
//
//        public boolean isSfdcAuth()
//        {
//            return this.sfdcAuth;
//        }
//
//        public void setSfdcAuth(boolean sfdcAuth)
//        {
//            this.sfdcAuth = sfdcAuth;
//        }
//    }
//
//    public static class Hook
//    {
//        protected String componentUrlScheme = "https";
//
//        protected String componentName;
//
//        protected String componentUri;
//
//        public String getComponentUrlScheme()
//        {
//            return componentUrlScheme;
//        }
//
//        public void setComponentUrlScheme(String componentUrlScheme)
//        {
//            this.componentUrlScheme = componentUrlScheme;
//        }
//
//        public String getComponentName()
//        {
//            return componentName;
//        }
//
//        public void setComponentName(String componentName)
//        {
//            this.componentName = componentName;
//        }
//
//        public String getComponentUri()
//        {
//            return componentUri;
//        }
//
//        public void setComponentUri(String componentUri)
//        {
//            this.componentUri = componentUri;
//        }
//    }
//
//    public String getSamesiteExcludes()
//    {
//        return samesiteExcludes;
//    }
//
//    public void setSamesiteExcludes(String samesiteExcludes)
//    {
//        this.samesiteExcludes = samesiteExcludes;
//    }
//
//    public static class Zuul
//    {
//        public Resources getResources()
//        {
//            return resources;
//        }
//
//        public void setResources(Resources resources)
//        {
//            this.resources = resources;
//        }
//
//        private Resources resources;
//
//        public static class Resources
//        {
//            String defaultResourceId;
//
//            public String getDefaultResourceId()
//            {
//                return defaultResourceId;
//            }
//
//            public void setDefaultResourceId(String defaultResourceId)
//            {
//                this.defaultResourceId = defaultResourceId;
//            }
//
//            String defaultReadResourceId;
//
//            public String getDefaultReadResourceId()
//            {
//                return defaultReadResourceId;
//            }
//
//            public void setDefaultReadResourceId(String defaultReadResourceId)
//            {
//                this.defaultReadResourceId = defaultReadResourceId;
//            }
//
//            boolean catchAll = false;
//
//            public boolean isCatchAll()
//            {
//                return catchAll;
//            }
//
//            public void setCatchAll(boolean catchAll)
//            {
//                this.catchAll = catchAll;
//            }
//
//            boolean readCatchAll = false;
//
//            public boolean isReadCatchAll()
//            {
//                return readCatchAll;
//            }
//
//            public void setReadCatchAll(boolean readCatchAll)
//            {
//                this.readCatchAll = readCatchAll;
//            }
//
//            List<String> internalIgnored;
//
//            public void setInternalIgnored(List<String> internalIgnored)
//            {
//                this.internalIgnored = new ArrayList<String>(internalIgnored);
//            }
//
//            public List<String> getInternalIgnored()
//            {
//                return this.internalIgnored;
//            }
//
//            List<String> ignored;
//
//            public void setIgnored(List<String> ignored)
//            {
//                this.ignored = new ArrayList<String>(ignored);
//            }
//
//            public List<String> getIgnored()
//            {
//                return this.ignored;
//            }
//
//            List<String> baseIgnored;
//
//            public List<String> getBaseIgnored()
//            {
//                return baseIgnored;
//            }
//
//            public void setBaseIgnored(List<String> baseIgnored)
//            {
//                this.baseIgnored = baseIgnored;
//            }
//        }
//    }
//
//    public static class Cors
//    {
//        Boolean enabled;
//
//        String allowedHeaders;
//
//        String allowedMethods;
//
//        String allowedOrigins;
//
//        Boolean allowCredentials;
//
//        Boolean applyMaxAge;
//
//        Long maxAge;
//
//        public String getAllowedHeaders()
//        {
//            return allowedHeaders;
//        }
//
//        public void setAllowedHeaders(String allowedHeaders)
//        {
//            this.allowedHeaders = allowedHeaders;
//        }
//
//        public String getAllowedMethods()
//        {
//            return allowedMethods;
//        }
//
//        public void setAllowedMethods(String allowedMethods)
//        {
//            this.allowedMethods = allowedMethods;
//        }
//
//        public String getAllowedOrigins()
//        {
//            return allowedOrigins;
//        }
//
//        public void setAllowedOrigins(String allowedOrigins)
//        {
//            this.allowedOrigins = allowedOrigins;
//        }
//
//        public Boolean getAllowCredentials()
//        {
//            return allowCredentials;
//        }
//
//        public void setAllowCredentials(Boolean allowCredentials)
//        {
//            this.allowCredentials = allowCredentials;
//        }
//
//        public Boolean getEnabled()
//        {
//            return enabled;
//        }
//
//        public void setEnabled(Boolean enabled)
//        {
//            this.enabled = enabled;
//        }
//
//        public Boolean getApplyMaxAge()
//        {
//            return applyMaxAge;
//        }
//
//        public void setApplyMaxAge(Boolean applyMaxAge)
//        {
//            this.applyMaxAge = applyMaxAge;
//        }
//
//        public Long getMaxAge()
//        {
//            return maxAge;
//        }
//
//        public void setMaxAge(Long maxAge)
//        {
//            this.maxAge = maxAge;
//        }
//    }
//
//    /* New Code */
//
//    public Map<String, String> getAdminUsername() {
//        return adminUsername;
//    }
//
//    public void setAdminUsername(Map<String, String> adminUsername) {
//        this.adminUsername = adminUsername;
//    }
//
//    public Map<String, String> getAdminPassword() {
//        return adminPassword;
//    }
//
//    public void setAdminPassword(Map<String, String> adminPassword) {
//        this.adminPassword = adminPassword;
//    }
//
//    public String getUsernameForTenant(String tenantId) {
//        return adminUsername.get(tenantId);
//    }
//
//    public String getPasswordForTenant(String tenantId) {
//        return adminPassword.get(tenantId);
//    }
//
//    public static class Admin {
//        private Map<String, String> username;
//        private Map<String, String> password;
//
//        public Map<String, String> getUsername() { return username; }
//        public void setUsername(Map<String, String> username) { this.username = username; }
//
//        public Map<String, String> getPassword() { return password; }
//        public void setPassword(Map<String, String> password) { this.password = password; }
//    }
//
//    public static class OAuthProperties {
//        private Map<String, String> clientId;
//        private Map<String, String> clientSecret;
//        private Map<String, String> tokenUri;
//
//        public Map<String, String> getClientId() { return clientId; }
//        public void setClientId(Map<String, String> clientId) { this.clientId = clientId; }
//
//        public Map<String, String> getClientSecret() { return clientSecret; }
//        public void setClientSecret(Map<String, String> clientSecret) { this.clientSecret = clientSecret; }
//
//        public Map<String, String> getTokenUri() { return tokenUri; }
//        public void setTokenUri(Map<String, String> tokenUri) { this.tokenUri = tokenUri; }
//    }
//}
//
