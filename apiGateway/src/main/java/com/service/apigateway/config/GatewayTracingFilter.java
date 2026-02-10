package com.service.apigateway.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

import io.micrometer.observation.Observation;
import io.micrometer.observation.ObservationRegistry;

/**
 * Ensures the API Gateway creates a trace span for every request so the gateway
 * appears in Jaeger. Spring Cloud Gateway MVC may not be auto-instrumented.
 */
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class GatewayTracingFilter extends OncePerRequestFilter {

    private final ObservationRegistry observationRegistry;

    public GatewayTracingFilter(ObservationRegistry observationRegistry) {
        this.observationRegistry = observationRegistry;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        Observation observation = Observation.createNotStarted("gateway.request", observationRegistry)
                .lowCardinalityKeyValue("uri", request.getRequestURI())
                .lowCardinalityKeyValue("method", request.getMethod());
        observation.observe(() -> {
            try {
                filterChain.doFilter(request, response);
            } catch (IOException | ServletException e) {
                throw new RuntimeException(e);
            }
        });
    }
}
