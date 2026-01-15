package com.manh.gateway.controller;


import com.manh.gateway.util.AuthServerUtil;
import com.manh.gateway.util.OAuthTokenResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthTokenTestController {

    private final AuthServerUtil authServerUtil;

    public AuthTokenTestController(AuthServerUtil authServerUtil) {
        this.authServerUtil = authServerUtil;
    }

    @GetMapping("/token/{tenantId}")
    public ResponseEntity<?> getTokenForTenant(@PathVariable String tenantId) {
        try {
            OAuthTokenResponse tokenResponse = authServerUtil.getOAuthToken(tenantId);
            return ResponseEntity.ok(tokenResponse);
        } catch (Exception e) {
            return ResponseEntity
                    .badRequest()
                    .body("Error fetching token for tenant '" + tenantId + "': " + e.getMessage());
        }
    }
}

