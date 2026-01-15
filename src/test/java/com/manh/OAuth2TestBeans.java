package com.manh;

import org.mockito.Mockito;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.security.oauth2.client.*;

@TestConfiguration
@Profile("test")
public class OAuth2TestBeans {

    @Bean
    public OAuth2AuthorizedClientService authorizedClientService() {
        return Mockito.mock(OAuth2AuthorizedClientService.class);
    }

    @Bean
    public OAuth2AuthorizedClientManager authorizedClientManager() {
        return Mockito.mock(OAuth2AuthorizedClientManager.class);
    }
}
