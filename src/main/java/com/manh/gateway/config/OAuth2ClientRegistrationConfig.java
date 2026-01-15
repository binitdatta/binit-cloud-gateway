//package com.manh.config;
//
//import org.springframework.boot.context.properties.EnableConfigurationProperties;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.oauth2.client.InMemoryOAuth2AuthorizedClientService;
//import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
//import org.springframework.security.oauth2.client.registration.ClientRegistration;
//import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
//import org.springframework.security.oauth2.client.registration.InMemoryClientRegistrationRepository;
//import org.springframework.security.oauth2.client.web.AuthenticatedPrincipalOAuth2AuthorizedClientRepository;
//import org.springframework.security.oauth2.client.web.OAuth2AuthorizedClientRepository;
//import org.springframework.security.oauth2.core.AuthorizationGrantType;
//
//import java.util.List;
//
//@Configuration
//@EnableConfigurationProperties(MultiTenantOAuth2Properties.class)
//public class OAuth2ClientRegistrationConfig {
//
//    @Bean
//    public ClientRegistrationRepository clientRegistrationRepository(MultiTenantOAuth2Properties properties) {
//        List<ClientRegistration> registrations = properties.getTenants().entrySet().stream()
//                .map(entry -> {
//                    String registrationId = entry.getKey();
//                    MultiTenantOAuth2Properties.TenantRegistration cfg = entry.getValue();
//                    return ClientRegistration.withRegistrationId(registrationId)
//                            .clientId(cfg.getClientId())
//                            .clientSecret(cfg.getClientSecret())
//                            .scope(cfg.getScope().split(","))
//                            .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
//                            .redirectUri("{baseUrl}/login/oauth2/code/{registrationId}")
//                            .issuerUri(cfg.getIssuerUri())
//                            .build();
//                })
//                .toList();
//
//        return new InMemoryClientRegistrationRepository(registrations);
//    }
//
////    @Bean
////    public OAuth2AuthorizedClientRepository authorizedClientRepository() {
////        return new AuthenticatedPrincipalOAuth2AuthorizedClientRepository();
////    }
//
//    @Bean
//    public OAuth2AuthorizedClientRepository authorizedClientRepository(
//            OAuth2AuthorizedClientService authorizedClientService) {
//        return new AuthenticatedPrincipalOAuth2AuthorizedClientRepository(authorizedClientService);
//    }
//
//    @Bean
//    public OAuth2AuthorizedClientService authorizedClientService(
//            ClientRegistrationRepository clientRegistrationRepository) {
//        return new InMemoryOAuth2AuthorizedClientService(clientRegistrationRepository);
//    }
//
//}
//
