package com.manh.gateway.util;


import com.manh.gateway.config.tenant.ManhSecurityAdminProperties;
import com.manh.gateway.config.tenant.TenantOAuthProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class AuthServerUtil {

    private final TenantOAuthProperties oauthProps;
    private final ManhSecurityAdminProperties adminProps;
    private final RestTemplate restTemplate = new RestTemplate();

    public OAuthTokenResponse getOAuthToken(String tenantId) {
        String tokenUri = oauthProps.getTokenUri().get(tenantId);
        String clientId = oauthProps.getClientId().get(tenantId);
        String clientSecret = oauthProps.getClientSecret().get(tenantId);
        String username = adminProps.getUsername().get(tenantId);
        String password = adminProps.getPassword().get(tenantId);

        if (tokenUri == null || clientId == null || clientSecret == null || username == null || password == null) {
            throw new IllegalArgumentException("Incomplete configuration for tenant: " + tenantId);
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));

        Map<String, String> params = new HashMap<>();
        params.put("grant_type", "password");
        params.put("client_id", clientId);
        params.put("client_secret", clientSecret);
        params.put("username", username);
        params.put("password", password);

        String body = params.entrySet()
                .stream()
                .map(e -> e.getKey() + "=" + e.getValue())
                .reduce((a, b) -> a + "&" + b)
                .orElse("");

        HttpEntity<String> request = new HttpEntity<>(body, headers);

        ResponseEntity<OAuthTokenResponse> response = restTemplate.exchange(
                tokenUri, HttpMethod.POST, request, OAuthTokenResponse.class
        );

        return response.getBody();
    }
}
