package com.service.shared.util;

import com.service.shared.exception.GlobalException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.codec.DecodingException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.util.retry.Retry;

import java.time.Duration;

@Service
@Slf4j
public class ClientUtil {
    private static final Duration RETRY_DELAY = Duration.ofSeconds(2);

    /**
     * Add Authorization Bearer header only when token is non-null and non-empty (e.g. when NAC auth is disabled, token is null).
     * Returns RequestHeadersSpec so callers can chain retrieve(). For POST with body, cast result to RequestBodySpec before bodyValue().
     */
    public static WebClient.RequestHeadersSpec<?> withOptionalAuth(WebClient.RequestHeadersSpec<?> spec, String accessToken) {
        if (accessToken != null && !accessToken.isEmpty()) {
            return spec.header("Authorization", "Bearer " + accessToken);
        }
        return spec;
    }
}
