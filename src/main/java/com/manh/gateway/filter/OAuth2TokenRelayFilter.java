package com.manh.gateway.filter;



import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.*;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Map;

@Component
public class OAuth2TokenRelayFilter extends OncePerRequestFilter {

    private final OAuth2AuthorizedClientService clientService;
    private final OAuth2AuthorizedClientManager clientManager;
    private final Map<String, ProxyAuthenticationProperties.Route> routes;

    public OAuth2TokenRelayFilter(OAuth2AuthorizedClientService clientService,
                                  OAuth2AuthorizedClientManager clientManager,
                                  ProxyAuthenticationProperties properties) {
        this.clientService = clientService;
        this.clientManager = clientManager;
        this.routes = properties.getRoutes();
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth instanceof OAuth2AuthenticationToken oauthToken) {
            String proxyId = request.getHeader("X-Proxy-Id");

            if (proxyId != null && routes.containsKey(proxyId)) {
                ProxyAuthenticationProperties.Route route = routes.get(proxyId);
                if (!ProxyAuthenticationProperties.Route.Scheme.OAUTH2.matches(route.getScheme().name())) {
                    return true; // Skip filter if not OAUTH2
                }
            }

            OAuth2AuthorizeRequest authorizeRequest = OAuth2AuthorizeRequest
                    .withClientRegistrationId(oauthToken.getAuthorizedClientRegistrationId())
                    .principal(oauthToken)
                    .build();

            OAuth2AuthorizedClient client = clientManager.authorize(authorizeRequest);

            if (client != null && client.getAccessToken() != null) {
                request.setAttribute("ACCESS_TOKEN", client.getAccessToken().getTokenValue());
                request.setAttribute("TOKEN_TYPE", client.getAccessToken().getTokenType().getValue());
                return false;
            }
        }

        return true; // Skip if not OAuth2 or no token
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String token = (String) request.getAttribute("ACCESS_TOKEN");
        String tokenType = (String) request.getAttribute("TOKEN_TYPE");

        if (token != null && tokenType != null) {
            HttpServletRequest wrappedRequest = new HttpServletRequestWrapperWithHeader(
                    request, "Authorization", tokenType + " " + token
            );
            filterChain.doFilter(wrappedRequest, response);
        } else {
            filterChain.doFilter(request, response);
        }
    }
}
