package com.manh.gateway.config.tenant;



import com.manh.gateway.authcache.TTLCache;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class TenantIssuerCacheLoader {

    private final TenantOAuthClientProperties clientProperties;
    private final TTLCache ttlCache;

    private final Map<String, String> tenantToHostMap = new ConcurrentHashMap<>();
    private final Map<String, String> hostToTenantMap = new ConcurrentHashMap<>();

    public TenantIssuerCacheLoader(
            @Qualifier("tenantOAuthClientProperties") TenantOAuthClientProperties clientProperties,
            TTLCache ttlCache
    ) {
        this.clientProperties = clientProperties;
        this.ttlCache = ttlCache;
    }

//    @PostConstruct
//    public void loadIntoCache() {
//        Map<String, TenantOAuthClientProperties.Provider> providers = clientProperties.getProvider();
//        if (providers != null) {
//            providers.forEach((tenant, provider) -> {
//                if (provider.getIssuerUri() != null) {
//                    ttlCache.cache("issuer-uri::" + tenant, provider.getIssuerUri(), 900);
//                }
//            });
//        }
//    }

    @PostConstruct
    public void loadIntoCache() {
        Map<String, TenantOAuthClientProperties.Provider> providers = clientProperties.getProvider();
        if (providers != null) {
            providers.forEach((tenantId, provider) -> {
                String issuerUri = provider.getIssuerUri();
                if (issuerUri != null) {
                    // Cache issuer URI in TTL cache
                    ttlCache.cache("issuer-uri::" + tenantId, issuerUri, 900);

                    // Extract host from issuer URI
                    try {
                        URI uri = new URI(issuerUri);
                        String host = uri.getHost();
                        if (host != null) {
                            tenantToHostMap.put(tenantId, host);
                            hostToTenantMap.put(host, tenantId);
                        }
                    } catch (URISyntaxException e) {
                        throw new RuntimeException("Invalid issuer URI for tenant: " + tenantId, e);
                    }
                }
            });
        }
    }

    public String getHostForTenant(String tenantId) {
        return tenantToHostMap.get(tenantId);
    }

    public String getTenantForHost(String host) {
        return hostToTenantMap.get(host);
    }

    public Map<String, String> getTenantToHostMap() {
        return tenantToHostMap;
    }

    public Map<String, String> getHostToTenantMap() {
        return hostToTenantMap;
    }
}
