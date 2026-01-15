package com.manh.gateway.config.tenant;


import com.manh.gateway.authcache.TTLCache;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/tenants")
public class TenantIssuerController {

    Logger logger = LoggerFactory.getLogger("TenantIssuerController");

    private final TTLCache ttlCache;
    private final TenantOAuthClientProperties clientProperties;

    public TenantIssuerController(TTLCache ttlCache, TenantOAuthClientProperties clientProperties) {
        this.ttlCache = ttlCache;
        this.clientProperties = clientProperties;
    }

    @GetMapping
    public ResponseEntity<String> test() {
        logger.info("Hit /api/tenants test endpoint");
        return ResponseEntity.ok("Tenant API is reachable.");
    }

    /**
     * Returns all tenant issuer URIs currently loaded in TTL cache
     */
    @GetMapping("/issuers")
    public ResponseEntity<Map<String, String>> getAllTenantIssuers() {
        Map<String, TenantOAuthClientProperties.Provider> providers = clientProperties.getProvider();
        Map<String, String> result = new HashMap<>();

        for (String tenant : providers.keySet()) {
            String issuer = ttlCache.get("issuer-uri::" + tenant);
            result.put(tenant, issuer != null ? issuer : "Not cached");
        }

        return ResponseEntity.ok(result);
    }

    /**
     * Returns issuer URI for a specific tenant
     */
    @GetMapping("/issuer")
    public ResponseEntity<?> getIssuerByTenant(@RequestParam("tenant") String tenant) {
        String issuer = ttlCache.get("issuer-uri::" + tenant);

        if (issuer == null) {
            return ResponseEntity.status(404).body("Issuer URI not found for tenant: " + tenant);
        }

        Map<String, String> response = Map.of("tenant", tenant, "issuer", issuer);
        return ResponseEntity.ok(response);
    }
}

