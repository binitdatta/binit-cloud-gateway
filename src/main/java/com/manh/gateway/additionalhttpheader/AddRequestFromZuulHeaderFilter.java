package com.manh.gateway.additionalhttpheader;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.HandlerFilterFunction;
import org.springframework.web.servlet.function.ServerRequest;
import org.springframework.web.servlet.function.ServerResponse;

@Configuration
public class AddRequestFromZuulHeaderFilter {

    private static final Logger logger = LoggerFactory.getLogger(AddRequestFromZuulHeaderFilter.class);
    private static final String HEADER_NAME = "RequestFromZuul";

    @Bean
    public HandlerFilterFunction<ServerResponse, ServerResponse> addZuulHeaderMvcFilter() {
        return (request, next) -> {
            ServerRequest newRequest = ServerRequest.from(request)
                    .headers(headers -> headers.set(HEADER_NAME, "true"))
                    .build();

            logger.info("Added header [{}: true] to request", HEADER_NAME);
            return next.handle(newRequest);
        };
    }
}

