package com.manh.gateway.filter;


import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.OAuth2AuthorizeRequest;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.web.servlet.function.HandlerFilterFunction;
import org.springframework.web.servlet.function.ServerRequest;
import org.springframework.web.servlet.function.ServerResponse;

@Configuration
public class TokenRelayFilter {

    Logger logger = LoggerFactory.getLogger("TokenRelayFilter");

    private final OAuth2AuthorizedClientManager clientManager;

    public TokenRelayFilter(OAuth2AuthorizedClientManager clientManager) {
        this.clientManager = clientManager;
    }


    @Bean
    public HandlerFilterFunction<ServerResponse, ServerResponse> tokenRelayMvcFilter(
            OAuth2AuthorizedClientManager clientManager) {

        return (request, next) -> {
            HttpServletRequest servletRequest = request.servletRequest();
            Authentication auth = (Authentication) servletRequest.getUserPrincipal();

            if (auth instanceof OAuth2AuthenticationToken oauthToken) {
                String registrationId = oauthToken.getAuthorizedClientRegistrationId();

                OAuth2AuthorizeRequest authorizeRequest = OAuth2AuthorizeRequest
                        .withClientRegistrationId(registrationId)
                        .principal(oauthToken)
                        .build();

                OAuth2AuthorizedClient authorizedClient = clientManager.authorize(authorizeRequest);

                if (authorizedClient != null && authorizedClient.getAccessToken() != null) {
                    String token = authorizedClient.getAccessToken().getTokenValue();
                    logger.info("Token :"+token);
                    ServerRequest newRequest = ServerRequest.from(request)
                            .headers(headers -> headers.set(HttpHeaders.AUTHORIZATION, "Bearer " + token))
                            .build();
                    logger.info("Added Bearer Token!");

                    return next.handle(newRequest);
                }
            }

            return next.handle(request);
        };
    }

}

