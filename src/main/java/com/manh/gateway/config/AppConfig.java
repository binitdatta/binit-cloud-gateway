package com.manh.gateway.config;

import com.nimbusds.jwt.JWT;
import com.nimbusds.jwt.JWTParser;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationManagerResolver;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.registration.InMemoryClientRegistrationRepository;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtDecoders;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationProvider;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.LoginUrlAuthenticationEntryPoint;
import org.springframework.web.servlet.function.HandlerFilterFunction;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

import java.util.HashMap;
import java.util.Map;

import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;
import static org.springframework.cloud.gateway.server.mvc.predicate.GatewayRequestPredicates.path;
import static org.springframework.security.config.Customizer.withDefaults;

@Profile("!test")
@Configuration
@EnableWebSecurity
public class AppConfig {

    Logger logger  = LoggerFactory.getLogger("AppConfig");

    private final HandlerFilterFunction<ServerResponse, ServerResponse> tokenRelayMvcFilter;
    private final HandlerFilterFunction<ServerResponse, ServerResponse> addZuulHeaderMvcFilter;

    public AppConfig(HandlerFilterFunction<ServerResponse, ServerResponse> tokenRelayMvcFilter,
                     HandlerFilterFunction<ServerResponse, ServerResponse> addZuulHeaderMvcFilter) {
        this.tokenRelayMvcFilter = tokenRelayMvcFilter;
        this.addZuulHeaderMvcFilter = addZuulHeaderMvcFilter;
    }

    @Bean
    public RouterFunction<ServerResponse> getRoute() {
        return route("my_routes")
                .route(path("/products/**"), http("http://localhost:30048/products"))
                .filter(addZuulHeaderMvcFilter)   // 🧩 First custom filter
                .filter(tokenRelayMvcFilter)  // 🔥 Token relay added here
                .build();
    }

    @Bean
    public SecurityFilterChain filterChainMT(HttpSecurity http,
                                             AuthenticationManagerResolver<HttpServletRequest> dynamicAuthenticationManagerResolver)
            throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // ✅ preferred in Spring Security 6.2+
//                .csrf(csrf -> csrf
//                        .ignoringRequestMatchers("/test-auth/token") // ✅ Allow CSRF bypass for this POST endpoint
//                        .ignoringRequestMatchers("/logout") // ✅ Allow CSRF bypass for this POST endpoint
//                )
                .authorizeHttpRequests(authz -> authz
                        .requestMatchers("/login/**", "/actuator/**").permitAll()
                        .requestMatchers("/test-auth/token", "/test-auth/token/**").permitAll()  // ✅ fix here
                        .requestMatchers("/api/tenants/**").authenticated()
                        .anyRequest().authenticated()
                )
                .oauth2Login(withDefaults())
                .oauth2Client(withDefaults())
                .logout(logout -> logout
                        .logoutSuccessUrl("/")             // Customize redirect after logout
                )
                .exceptionHandling(ex -> ex.authenticationEntryPoint(new LoginUrlAuthenticationEntryPoint("/login")))
                .oauth2ResourceServer(oauth2 ->
                        oauth2.authenticationManagerResolver(dynamicAuthenticationManagerResolver) // ✅ inject the bean
                );
        return http.build();
    }

    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {
        JwtAuthenticationConverter jwtAuthenticationConverter = new JwtAuthenticationConverter();
        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(new GrantedAuthoritiesExtractor());
        return jwtAuthenticationConverter;
    }

    @Bean
    public AuthenticationManagerResolver<HttpServletRequest> dynamicAuthenticationManagerResolver(
            ClientRegistrationRepository registrationRepository) {

        Map<String, AuthenticationManager> managersByIssuer = new HashMap<>();

        if (registrationRepository instanceof InMemoryClientRegistrationRepository registrations) {
            registrations.forEach(reg -> {
                String issuerUri = reg.getProviderDetails().getIssuerUri();
                logger.info("Registering JWT decoder for issuer: {}", issuerUri);

                JwtDecoder jwtDecoder = JwtDecoders.fromIssuerLocation(issuerUri);
                JwtAuthenticationProvider provider = new JwtAuthenticationProvider(jwtDecoder);
                provider.setJwtAuthenticationConverter(jwtAuthenticationConverter());

                managersByIssuer.put(issuerUri, provider::authenticate);
            });
        }

        return request -> {
            String token = resolveToken(request);
            if (token != null) {
                try {
                    JWT jwt = JWTParser.parse(token);
                    String issuer = jwt.getJWTClaimsSet().getIssuer();
                    logger.info("JWT Issuer: {}", issuer);

                    AuthenticationManager manager = managersByIssuer.get(issuer);
                    if (manager != null) {
                        return manager;
                    }
                    throw new BadCredentialsException("Unknown issuer: " + issuer);
                } catch (Exception ex) {
                    throw new BadCredentialsException("Invalid token", ex);
                }
            }
            throw new AuthenticationCredentialsNotFoundException("No JWT token found in request");
        };
    }


    private String resolveToken(HttpServletRequest request) {
        String bearer = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (bearer != null && bearer.startsWith("Bearer ")) {
            return bearer.substring(7);
        }
        return null;
    }



}
