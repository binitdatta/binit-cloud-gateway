package com.manh.gateway.util;


import com.manh.cp.organization.organization.client.dto.GrantDTO;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriTemplate;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

@Service
public class GrantsCacheWrapper {

    private static final Logger logger = LoggerFactory.getLogger(GrantsCacheWrapper.class);

    private final Map<String, List<GrantDTO>> grantsMap = new ConcurrentHashMap<>();
    private final Map<String, Set<UriTemplate>> userUriMap = new ConcurrentHashMap<>();

    private static final List<String> METHODS = List.of("GET", "PUT", "DELETE");

    @PostConstruct
    public void init() {
        logger.info("Initialized GrantsCacheService with ConcurrentHashMap");
    }

    private String key(String tenantId, String userId, String orgId, String method) {
        return (tenantId == null ? "" : tenantId) + "::" + userId + "::" + orgId + "::" + method;
    }

    public void addUriAccess(String tenantId, String userId, String orgId, String method, UriTemplate uri) {
        String k = key(tenantId, userId, orgId, method);
        userUriMap.computeIfAbsent(k, ignore -> ConcurrentHashMap.newKeySet()).add(uri);
    }

    public Set<UriTemplate> getAuthorizedUris(String tenantId, String userId, String orgId, String method) {
        return userUriMap.getOrDefault(key(tenantId, userId, orgId, method), Collections.emptySet());
    }

    public boolean isUserAuthorized(String tenantId, String userId, String orgId, String method, String requestUri) {
        return getAuthorizedUris(tenantId, userId, orgId, method)
                .stream()
                .anyMatch(template -> template.matches(requestUri));
    }

    public List<GrantDTO> getOrComputeGrants(String key, Function<String, List<GrantDTO>> mappingFn) {
        return grantsMap.computeIfAbsent(key, mappingFn);
    }

    public void putGrants(String key, List<GrantDTO> grants) {
        grantsMap.put(key, grants);
    }

    public void removeByUserIdAndOrgId(String userId, String orgId) {
        String prefix = userId + "::" + (orgId.equals("*") ? "" : orgId);
        cleanByPrefix(prefix);
    }

    public void removeByTenantUserAndOrg(String tenantId, String userId, String orgId) {
        String prefix = tenantId + "::" + userId + "::" + (orgId.equals("*") ? "" : orgId);
        cleanByPrefix(prefix);
    }

    private void cleanByPrefix(String prefix) {
        // Clean grantsMap
        grantsMap.keySet().removeIf(k -> k.startsWith(prefix));

        // Clean userUriMap
        for (String method : METHODS) {
            userUriMap.keySet().removeIf(k -> k.startsWith(prefix + "::" + method));
        }
    }

    @Scheduled(fixedDelayString = "${grants.cache.ttl.millis:1209600000}") // 14 days by default
    public void clearAll() {
        logger.info("Clearing grants and URI access maps");
        grantsMap.clear();
        userUriMap.clear();
    }

    public Map<String, List<GrantDTO>> getGrantCache() {
        return Collections.unmodifiableMap(grantsMap);
    }

    public Map<String, Set<UriTemplate>> getUriAccessCache() {
        return Collections.unmodifiableMap(userUriMap);
    }
}

