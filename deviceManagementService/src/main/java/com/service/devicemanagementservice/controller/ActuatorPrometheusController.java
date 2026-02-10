package com.service.devicemanagementservice.controller;

import io.micrometer.prometheusmetrics.PrometheusMeterRegistry;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Serves /actuator/prometheus so Prometheus can scrape this service.
 * Ensures the request is handled by RequestMappingHandlerMapping before any
 * static resource handler (avoids NoResourceFoundException).
 */
@RestController
public class ActuatorPrometheusController {

    private static final String PROMETHEUS_CONTENT_TYPE = "text/plain; version=0.0.4; charset=utf-8";

    private final PrometheusMeterRegistry registry;

    public ActuatorPrometheusController(PrometheusMeterRegistry registry) {
        this.registry = registry;
    }

    @GetMapping(path = "/actuator/prometheus", produces = PROMETHEUS_CONTENT_TYPE)
    public String prometheus() {
        return registry.scrape();
    }
}
