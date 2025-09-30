package com.big8commerce.gateway.filter;

import com.big8commerce.core.service.JwtService;
import com.big8commerce.core.service.UserService;
import com.big8commerce.model.entity.User;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class JwtAuthenticationFilter implements GlobalFilter {

    private final JwtService jwtService;
    private final UserService userService;

    public JwtAuthenticationFilter(
            JwtService jwtService,
            UserService userService
    ) {
        this.jwtService = jwtService;
        this.userService = userService;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();

        if(request.getURI().getPath().contains("/auth")) {
            return chain.filter(exchange);
        }
        if (isAuthMissing(request)) {
            chain.filter(exchange);
            return this.onError(exchange, HttpStatus.UNAUTHORIZED);
        }

        try {
            final String jwt = getAuthHeader(request);
            final String username = jwtService.extractUsername(jwt);

            if (username != null ) {
               User user = userService.getUser(username);

                if (!jwtService.isTokenValid(jwt, user)) {
                    return this.onError(exchange, HttpStatus.UNAUTHORIZED);
                }
            }
        } catch (Exception ex) {
           return this.onError(exchange, HttpStatus.UNAUTHORIZED);
        }

        return chain.filter(exchange);
    }

    private Mono<Void> onError(ServerWebExchange exchange, HttpStatusCode httpStatus) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(httpStatus);
        return response.setComplete();
    }

    private String getAuthHeader(ServerHttpRequest request) {
        return request.getHeaders().getOrEmpty("Authorization").get(0);
    }

    private boolean isAuthMissing(ServerHttpRequest request) {
        return !request.getHeaders().containsKey("Authorization");
    }

}