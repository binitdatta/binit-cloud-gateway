//package com.manh.gateway.controller;
//
//import com.manh.gateway.util.OAuth2Util;
//import com.manh.gateway.util.OAuthTokenResponse;
//import lombok.Data;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.oauth2.core.OAuth2AccessToken;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/test-auth")
//public class OAuthUtilTestController {
//
//    Logger logger  = LoggerFactory.getLogger("OAuthUtilTestController");
//
//    private final OAuth2Util oauth2Util;
//
//    public OAuthUtilTestController(OAuth2Util oauth2Util) {
//        this.oauth2Util = oauth2Util;
//    }
//
////    @PostMapping("/token")
////    public ResponseEntity<?> getToken(@RequestBody TokenRequest request) {
////        try {
////            OAuth2Util.OAuthTokenResponse tokenResponse = oauth2Util.getAccessToken(
////                    request.getTokenUrl(),
////                    request.getClientId(),
////                    request.getClientSecret(),
////                    request.getUsername(),
////                    request.getPassword()
////            );
////            return ResponseEntity.ok(tokenResponse);
////        } catch (Exception ex) {
////            return ResponseEntity.badRequest().body("Error: " + ex.getMessage());
////        }
////    }
//
////    @PostMapping(value = "/token", consumes = "application/x-www-form-urlencoded")
////    public ResponseEntity<?> getToken(@ModelAttribute TokenRequest request) {
////        try {
////            OAuth2Util.OAuthTokenResponse tokenResponse = oauth2Util.getAccessToken(
////                    request.getTokenUrl(),
////                    request.getClientId(),
////                    request.getClientSecret(),
////                    request.getUsername(),
////                    request.getPassword()
////            );
////            return ResponseEntity.ok(tokenResponse);
////        } catch (Exception ex) {
////            return ResponseEntity.badRequest().body("Error: " + ex.getMessage());
////        }
////    }
//
////    @PostMapping(value = "/token", consumes = "application/x-www-form-urlencoded")
////    public ResponseEntity<?> getToken(
////            @RequestParam("tokenUrl") String tokenUrl,
////            @RequestParam("clientId") String clientId,
////            @RequestParam("clientSecret") String clientSecret,
////            @RequestParam("username") String username,
////            @RequestParam("password") String password
////    ) {
////        try {
////            logger.info("tokenUrl :" + tokenUrl);
////            logger.info("clientId :" + clientId);
////            logger.info("clientSecret :" + clientSecret);
////            logger.info("username :" + username);
////            logger.info("password :" + password);
////
////            OAuth2Util.OAuthTokenResponse tokenResponse = oauth2Util.getAccessToken(
////                    tokenUrl, clientId, clientSecret, username, password
////            );
////            return ResponseEntity.ok(tokenResponse);
////        } catch (Exception ex) {
////            return ResponseEntity.badRequest().body("Error: " + ex.getMessage());
////        }
////    }
//
//    @PostMapping(value = "/token", consumes = "application/json")
//    public ResponseEntity<?> getToken(@RequestBody TokenRequest request) {
//        try {
//                        logger.info("tokenUrl :" + request.tokenUrl);
//            logger.info("clientId :" + request.clientId);
//            logger.info("clientSecret :" + request.clientSecret);
//            logger.info("username :" + request.username);
//            logger.info("password :" + request.password);
//            OAuth2AccessToken tokenResponse = oauth2Util.getAccessToken(
//                    request.getTokenUrl(),
//                    request.getClientId(),
//                    request.getClientSecret(),
//                    request.getUsername(),
//                    request.getPassword()
//            );
//            return ResponseEntity.ok(tokenResponse);
//        } catch (Exception ex) {
//            return ResponseEntity.badRequest().body("Error: " + ex.getMessage());
//        }
//    }
//
//    @Data
//    public static class TokenRequest {
//        private String tokenUrl;
//        private String clientId;
//        private String clientSecret;
//        private String username;
//        private String password;
//    }
//}
