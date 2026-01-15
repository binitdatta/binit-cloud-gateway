////package com.manh.gateway.authorization;
////
////import com.manh.gateway.util.OAuth2Util;
////import org.slf4j.Logger;
////import org.slf4j.LoggerFactory;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.core.env.Environment;
////import org.springframework.security.oauth2.core.OAuth2AccessToken;
////
////import java.time.Instant;
////import java.util.Map;
////import java.util.concurrent.ConcurrentHashMap;
////import com.manh.gateway.config.ManhSecurityProperties;
////import org.springframework.stereotype.Component;
////import org.springframework.util.CollectionUtils;
////
////@Component
////public class AccessTokenHelper {
////
////    Logger logger  = LoggerFactory.getLogger("AccessTokenHelper");
////
////    @Autowired
////    private Environment environment;
////
////    private Map<String, Map<String, OAuth2AccessToken>> adminTokenCache = new ConcurrentHashMap<>();
////
////    @Autowired
////    ManhSecurityProperties manhSecurityProperties;
////
////    public String getToken(String tenantId, boolean cacheIt)
////    {
////        Map<String, OAuth2AccessToken> oauthTokenCacheByTenant = adminTokenCache.get(tenantId);
////        String username = manhSecurityProperties.getKeycloakAdmin();
////        if (!CollectionUtils.isEmpty(oauthTokenCacheByTenant))
////        {
////            OAuth2AccessToken oAuth2AccessToken = oauthTokenCacheByTenant.get(username);
////            if (oAuth2AccessToken != null) {
////                Instant expiresAt = oAuth2AccessToken.getExpiresAt();
////                boolean expired = expiresAt == null || Instant.now().isAfter(expiresAt.minusSeconds(30)); // optional buffer
////
////                if (expired) {
////                    logger.debug("OAuth Admin token expired or about to expire. Expired: {}", expired);
////                    OAuth2AccessToken token = getAdminTokenFromKeycloak(tenantId, username);
////                    adminTokenCache.get(tenantId).put(username, token);
////                    return token.getTokenValue();
////                } else {
////                    logger.debug("Returning the non-expired admin token for Keycloak");
////                    return oAuth2AccessToken.getTokenValue();
////                }
////            }
////        }
////        else
////        {
////            OAuth2AccessToken token = getAdminTokenFromKeycloak(tenantId, username);
////            adminTokenCache.put(tenantId, new ConcurrentHashMap<String, OAuth2AccessToken>());
////            adminTokenCache.get(tenantId).put(username, token);
////            return token.getTokenValue();
////        }
////        return "";
////    }
////
////    private OAuth2AccessToken getAdminTokenFromKeycloak(String tenantId, String username) {
////        logger.info("Calling Keycloak to get admin access token using the user {} for the tenant {}", username, tenantId);
////
////        // Read from your tenant-specific configuration path
////        String clientId = this.environment.getProperty("tenant.oauth2.clientId." + tenantId);
////        String clientSecret = this.environment.getProperty("tenant.oauth2.clientSecret." + tenantId);
////        String tokenUri = this.environment.getProperty("tenant.oauth2.tokenUri." + tenantId);
////        String adminPassword = this.environment.getProperty("manh.security.admin.password." + tenantId);
////
////        if (clientId == null || clientSecret == null || tokenUri == null || adminPassword == null) {
////            throw new IllegalArgumentException("Missing OAuth2 configuration for tenant: " + tenantId);
////        }
////
////        OAuth2Util oAuth2Util = new OAuth2Util();
////        return oAuth2Util.getAccessToken(tokenUri, clientId, clientSecret, username, adminPassword);
////    }
////
////}
//
//package com.manh.gateway.authorization;
//
//import com.manh.gateway.config.ManhSecurityProperties;
//import com.manh.gateway.util.OAuth2Util;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.security.oauth2.core.OAuth2AccessToken;
//import org.springframework.stereotype.Component;
//import org.springframework.util.CollectionUtils;
//
//import java.time.Instant;
//import java.util.Map;
//import java.util.concurrent.ConcurrentHashMap;
//
//@Component
//public class AccessTokenHelper {
//
//    private static final Logger logger = LoggerFactory.getLogger("AccessTokenHelper");
//
//    private final ManhSecurityProperties manhSecurityProperties;
//    private final Map<String, Map<String, OAuth2AccessToken>> adminTokenCache = new ConcurrentHashMap<>();
//
//    public AccessTokenHelper(ManhSecurityProperties manhSecurityProperties) {
//        this.manhSecurityProperties = manhSecurityProperties;
//    }
//
//    public String getToken(String tenantId, boolean cacheIt) {
//        String username = manhSecurityProperties.getAdmin().getUsername().get(tenantId);
//        String password = manhSecurityProperties.getAdmin().getPassword().get(tenantId);
//        if (username == null || password == null) {
//            logger.error("Missing admin username/password for tenant {}", tenantId);
//            throw new IllegalArgumentException("Missing admin credentials for tenant: " + tenantId);
//        }
//
//        Map<String, OAuth2AccessToken> tenantTokenCache = adminTokenCache.get(tenantId);
//        if (!CollectionUtils.isEmpty(tenantTokenCache)) {
//            OAuth2AccessToken token = tenantTokenCache.get(username);
//            if (token != null && !isExpired(token)) {
//                logger.debug("Returning non-expired admin token for tenant {}", tenantId);
//                return token.getTokenValue();
//            }
//        }
//
//        logger.debug("Fetching fresh token for tenant {}", tenantId);
//        OAuth2AccessToken newToken = getAdminTokenFromKeycloak(tenantId, username, password);
//        adminTokenCache
//                .computeIfAbsent(tenantId, t -> new ConcurrentHashMap<>())
//                .put(username, newToken);
//
//        return newToken.getTokenValue();
//    }
//
//    private boolean isExpired(OAuth2AccessToken token) {
//        Instant expiresAt = token.getExpiresAt();
//        return expiresAt == null || Instant.now().isAfter(expiresAt.minusSeconds(30));
//    }
//
//    private OAuth2AccessToken getAdminTokenFromKeycloak(String tenantId, String username, String password) {
//        ManhSecurityProperties.OAuthProperties oauthProps = manhSecurityProperties.getOauth2();
//
//        String clientId = oauthProps.getClientId().get(tenantId);
//        String clientSecret = oauthProps.getClientSecret().get(tenantId);
//        String tokenUri = oauthProps.getTokenUri().get(tenantId);
//
//        if (clientId == null || clientSecret == null || tokenUri == null) {
//            logger.error("Missing OAuth2 configuration for tenant {}", tenantId);
//            throw new IllegalArgumentException("Missing OAuth2 configuration for tenant: " + tenantId);
//        }
//
//        logger.info("Calling Keycloak to get admin access token using the user {} for the tenant {}", username, tenantId);
//        OAuth2Util oAuth2Util = new OAuth2Util();
//        return oAuth2Util.getAccessToken(tokenUri, clientId, clientSecret, username, password);
//    }
//}

package com.manh.gateway.authorization;

import com.manh.gateway.util.OAuth2Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.security.oauth2.core.OAuth2AccessToken;

import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import com.manh.gateway.config.ManhSecurityProperties;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;


@Component
public class AccessTokenHelper {

    private static final Logger logger = LoggerFactory.getLogger("AccessTokenHelper");

    private final ManhSecurityProperties manhSecurityProperties;
    private final Map<String, Map<String, OAuth2AccessToken>> adminTokenCache = new ConcurrentHashMap<>();

    public AccessTokenHelper(ManhSecurityProperties manhSecurityProperties) {
        this.manhSecurityProperties = manhSecurityProperties;
    }

    public String getToken(String tenantId, boolean cacheIt) {
        String username = manhSecurityProperties.getAdmin().getUsername().get(tenantId);
        String password = manhSecurityProperties.getAdmin().getPassword().get(tenantId);

        if (username == null || password == null) {
            logger.error("Missing admin credentials for tenant {}", tenantId);
            throw new IllegalArgumentException("Missing admin credentials for tenant: " + tenantId);
        }

        Map<String, OAuth2AccessToken> tokenCache = adminTokenCache.get(tenantId);
        if (!CollectionUtils.isEmpty(tokenCache)) {
            OAuth2AccessToken token = tokenCache.get(username);
            if (token != null && !isExpired(token)) {
                logger.debug("Returning valid cached token for tenant {}", tenantId);
                return token.getTokenValue();
            }
        }

        OAuth2AccessToken freshToken = getAdminTokenFromKeycloak(tenantId, username, password);
        adminTokenCache
                .computeIfAbsent(tenantId, t -> new ConcurrentHashMap<>())
                .put(username, freshToken);

        return freshToken.getTokenValue();
    }

    private boolean isExpired(OAuth2AccessToken token) {
        Instant expiresAt = token.getExpiresAt();
        return expiresAt == null || Instant.now().isAfter(expiresAt.minusSeconds(30));
    }

    private OAuth2AccessToken getAdminTokenFromKeycloak(String tenantId, String username, String password) {
        ManhSecurityProperties.OAuthProperties props = manhSecurityProperties.getOauth2();

        String clientId = props.getClientId().get(tenantId);
        String clientSecret = props.getClientSecret().get(tenantId);
        String tokenUri = props.getTokenUri().get(tenantId);
        logger.info("client id : "+clientId);
        logger.info("clientSecret  : "+clientSecret);
        logger.info("tokenUri  : "+tokenUri);
        logger.info("username  : "+username);
        logger.info("password  : "+password);

        if (clientId == null || clientSecret == null || tokenUri == null) {
            logger.error("Missing OAuth2 client config for tenant {}", tenantId);
            throw new IllegalArgumentException("OAuth2 client config missing for tenant: " + tenantId);
        }

        logger.info("Fetching admin token from Keycloak for tenant {}", tenantId);
        return new OAuth2Util().getAccessToken(tokenUri, clientId, clientSecret, username, password);
    }
}
