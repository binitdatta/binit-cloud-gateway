package com.manh.gateway.controller;


import com.manh.gateway.authorization.AccessTokenHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * A simple test controller for manually triggering token retrieval logic.
 * This is unsecured due to permitAll() in the security config for /test-auth/token/**
 */
@RestController
@RequestMapping("/test-auth")
public class AccessTokenTestController {

    private static final Logger logger = LoggerFactory.getLogger(AccessTokenTestController.class);

    private final AccessTokenHelper accessTokenHelper;

    public AccessTokenTestController(AccessTokenHelper accessTokenHelper) {
        this.accessTokenHelper = accessTokenHelper;
    }

    @GetMapping("/token/{tenantId}")
    public ResponseEntity<String> getTokenForTenant(@PathVariable String tenantId) {
        logger.info("Retrieving admin token for tenant: {}", tenantId);

        try {
            String token = accessTokenHelper.getToken(tenantId, true); // true = cache it
            return ResponseEntity.ok(token);
        } catch (Exception ex) {
            logger.error("Failed to retrieve token for tenant {}", tenantId, ex);
            return ResponseEntity.internalServerError().body("Error: " + ex.getMessage());
        }
    }
}
