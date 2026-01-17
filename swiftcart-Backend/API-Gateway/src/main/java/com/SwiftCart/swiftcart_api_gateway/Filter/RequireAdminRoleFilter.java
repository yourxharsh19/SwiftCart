package com.SwiftCart.swiftcart_api_gateway.Filter;

import com.SwiftCart.swiftcart_api_gateway.Service.JwtService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Component
public class RequireAdminRoleFilter extends AbstractGatewayFilterFactory<RequireAdminRoleFilter.Config> {

    private final JwtService jwtService;
    private final ObjectMapper objectMapper;

    public RequireAdminRoleFilter(JwtService jwtService, ObjectMapper objectMapper) {
        super(Config.class);
        this.jwtService = jwtService;
        this.objectMapper = objectMapper;
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            String authorizationHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
            
            if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
                return handleError(exchange, HttpStatus.UNAUTHORIZED, "Missing or invalid authorization header");
            }

            String token = authorizationHeader.substring(7);
            
            try {
                if (!jwtService.validateToken(token)) {
                    return handleError(exchange, HttpStatus.UNAUTHORIZED, "Invalid or expired token");
                }

                String role = jwtService.extractRole(token);
                if (!"ADMIN".equalsIgnoreCase(role)) {
                    return handleError(exchange, HttpStatus.FORBIDDEN, "Access denied. Admin role required.");
                }
            } catch (Exception e) {
                return handleError(exchange, HttpStatus.UNAUTHORIZED, "Token validation failed: " + e.getMessage());
            }

            return chain.filter(exchange);
        };
    }

    private Mono<Void> handleError(ServerWebExchange exchange, HttpStatus status, String message) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(status);
        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("status", status.value());
        errorResponse.put("error", status.getReasonPhrase());
        errorResponse.put("message", message);
        errorResponse.put("path", exchange.getRequest().getPath().toString());

        try {
            String json = objectMapper.writeValueAsString(errorResponse);
            DataBuffer buffer = response.bufferFactory().wrap(json.getBytes(StandardCharsets.UTF_8));
            return response.writeWith(Mono.just(buffer));
        } catch (JsonProcessingException e) {
            String fallbackJson = "{\"status\":" + status.value() + ",\"error\":\"" + 
                status.getReasonPhrase() + "\",\"message\":\"" + message + "\"}";
            DataBuffer buffer = response.bufferFactory().wrap(fallbackJson.getBytes(StandardCharsets.UTF_8));
            return response.writeWith(Mono.just(buffer));
        }
    }

    public static class Config {
        // Configuration properties can be added here if needed
    }
}
