package com.apiGateway.filter;

import com.apiGateway.exception.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
public class AuthFilter extends AbstractGatewayFilterFactory<AuthFilter.Config> {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private Validator validator;

    public AuthFilter() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {

        return (exchange, chain) -> {

            if (validator.predicate.test(exchange.getRequest())) {

                if (!exchange.getRequest()
                        .getHeaders()
                        .containsKey(HttpHeaders.AUTHORIZATION)) {

                    throw new BadRequestException(
                            "Authorization header is missing",
                            HttpStatus.UNAUTHORIZED
                    );
                }

                String authHeader = exchange.getRequest()
                        .getHeaders()
                        .getFirst(HttpHeaders.AUTHORIZATION);

                if (authHeader == null || !authHeader.startsWith("Bearer ")) {

                    throw new BadRequestException(
                            "Invalid Authorization header",
                            HttpStatus.UNAUTHORIZED
                    );
                }

                String token = authHeader.substring(7);

                try {
                    jwtUtil.validateToke(token);

                } catch (Exception e) {

                    throw new BadRequestException(
                            "Invalid or expired token",
                            HttpStatus.UNAUTHORIZED
                    );
                }
            }

            return chain.filter(exchange);
        };
    }

    public static class Config {
    }
}