//package com.manh.gateway.util;
//
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.http.*;
//import org.springframework.security.oauth2.core.OAuth2AccessToken;
//import org.springframework.util.LinkedMultiValueMap;
//import org.springframework.util.MultiValueMap;
//import org.springframework.web.client.RestTemplate;
//
//public class OAuth2Util {
//
//    private static final Logger logger = LoggerFactory.getLogger(OAuth2Util.class);
//
//    private final RestTemplate restTemplate;
//
//    public OAuth2Util() {
//        this.restTemplate = new RestTemplate();
//    }
//
//    public OAuth2AccessToken getAccessToken(String tokenUri, String clientId, String clientSecret,
//                                                    String username, String password) {
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
//
//        logger.info("Getting token from [{}]", tokenUri);
//        logger.info("Client ID: {}", clientId);
//        logger.info("Client Secret: {}", clientSecret);
//        logger.info("Username: {}", username);
//        logger.info("Password: {}", password);
//
//        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
//        formData.add("grant_type", "password");
//        formData.add("client_id", clientId);
//        formData.add("client_secret", clientSecret);
//        formData.add("username", username);
//        formData.add("password", password);
//
//        HttpEntity<MultiValueMap<String, String>> requestEntity = new HttpEntity<>(formData, headers);
//
//        try {
//            ResponseEntity<OAuth2AccessToken> response = restTemplate.exchange(
//                    tokenUri,
//                    HttpMethod.POST,
//                    requestEntity,
//                    OAuth2AccessToken.class
//            );
//
//            return response.getBody();
//        } catch (Exception ex) {
//            logger.error("Error retrieving access token from Keycloak at [{}]: {}", tokenUri, ex.getMessage(), ex);
//            throw new RuntimeException("Failed to retrieve access token from Keycloak", ex);
//        }
//    }
//}

package com.manh.gateway.util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.manh.gateway.util.OAuth2TokenResponse;
import org.springframework.http.*;
import org.springframework.security.oauth2.core.OAuth2AccessToken;
import org.springframework.security.oauth2.core.OAuth2AccessToken.TokenType;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.time.Instant;

public class OAuth2Util {

    private static final Logger logger = LoggerFactory.getLogger(OAuth2Util.class);
    private final RestTemplate restTemplate;

    public OAuth2Util() {
        this.restTemplate = new RestTemplate();
    }

    public OAuth2AccessToken getAccessToken(String tokenUri, String clientId, String clientSecret,
                                            String username, String password) {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("grant_type", "password");
        formData.add("client_id", clientId);
        formData.add("client_secret", clientSecret);
        formData.add("username", username);
        formData.add("password", password);

        HttpEntity<MultiValueMap<String, String>> requestEntity = new HttpEntity<>(formData, headers);

        try {
            ResponseEntity<OAuth2TokenResponse> response = restTemplate.exchange(
                    tokenUri,
                    HttpMethod.POST,
                    requestEntity,
                    OAuth2TokenResponse.class
            );

            OAuth2TokenResponse tokenResponse = response.getBody();

            return new OAuth2AccessToken(
                    TokenType.BEARER,
                    tokenResponse.getAccessToken(),
                    Instant.now(),
                    Instant.now().plusSeconds(tokenResponse.getExpiresIn())
            );
        } catch (Exception ex) {
            logger.error("Error retrieving access token from Keycloak at [{}]: {}", tokenUri, ex.getMessage(), ex);
            throw new RuntimeException("Failed to retrieve access token from Keycloak", ex);
        }
    }
}
