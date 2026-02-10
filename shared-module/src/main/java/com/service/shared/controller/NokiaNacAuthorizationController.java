package com.service.shared.controller;

import com.service.shared.annotation.MethodCode;
import com.service.shared.dto.GlobalResponse;
import com.service.shared.dto.NokiaNacTokenRequestDTO;
import com.service.shared.service.NokiaNacAuthorizationService;
import com.service.shared.service.NokiaNacTokenManager;
import com.service.shared.util.ResponseHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller for Nokia NAC OAuth2 Authorization endpoints
 * Handles token requests and authorization flows
 */
@Slf4j
@RestController
@RequestMapping("/nokia-nac/authorization")
public class NokiaNacAuthorizationController {

    private final NokiaNacAuthorizationService authorizationService;

    @Autowired(required = false)
    private NokiaNacTokenManager tokenManager;

    public NokiaNacAuthorizationController(NokiaNacAuthorizationService authorizationService) {
        this.authorizationService = authorizationService;
    }

    /**
     * Request access token using client credentials grant
     */
    @PostMapping("/token/client-credentials")
    @MethodCode(value = "NA001", description = "Request token using client credentials grant")
    public ResponseEntity<GlobalResponse> requestClientCredentialsToken(
            @RequestParam String clientId,
            @RequestParam String clientSecret,
            @RequestParam(required = false) String scope) {
        return ResponseEntity.ok(authorizationService.requestClientCredentialsToken(clientId, clientSecret, scope));
    }

    /**
     * Request access token using authorization code grant
     */
    @PostMapping("/token/authorization-code")
    @MethodCode(value = "NA002", description = "Request token using authorization code grant")
    public ResponseEntity<GlobalResponse> requestAuthorizationCodeToken(
            @RequestParam String code,
            @RequestParam String redirectUri,
            @RequestParam String clientId,
            @RequestParam String clientSecret) {
        return ResponseEntity.ok(authorizationService.requestAuthorizationCodeToken(code, redirectUri, clientId, clientSecret));
    }

    /**
     * Refresh access token
     */
    @PostMapping("/token/refresh")
    @MethodCode(value = "NA003", description = "Refresh access token")
    public ResponseEntity<GlobalResponse> refreshToken(
            @RequestParam String refreshToken,
            @RequestParam String clientId,
            @RequestParam String clientSecret) {
        return ResponseEntity.ok(authorizationService.refreshToken(refreshToken, clientId, clientSecret));
    }

    /**
     * Request token using custom token request
     */
    @PostMapping("/token")
    @MethodCode(value = "NA004", description = "Request token with custom grant type")
    public ResponseEntity<GlobalResponse> requestToken(@RequestBody NokiaNacTokenRequestDTO tokenRequest) {
        return ResponseEntity.ok(authorizationService.requestToken(tokenRequest));
    }

    /**
     * Get authorization URL for authorization code flow
     */
    @GetMapping("/authorize")
    @MethodCode(value = "NA005", description = "Get authorization URL")
    public ResponseEntity<GlobalResponse> getAuthorizationUrl(
            @RequestParam String clientId,
            @RequestParam String redirectUri,
            @RequestParam(required = false) String scope,
            @RequestParam(required = false) String state) {
        return ResponseEntity.ok(authorizationService.getAuthorizationUrl(clientId, redirectUri, scope, state));
    }

    /**
     * Verify Nokia NAC token flow: fetches client credentials and obtains an access token from the NAC server.
     * Use this to confirm the authorization server is reachable and credentials/token endpoint work.
     */
    @GetMapping("/verify")
    @MethodCode(value = "NA006", description = "Verify NAC token flow (credentials + token)")
    public ResponseEntity<GlobalResponse> verifyTokenFlow() {
        if (tokenManager == null) {
            return ResponseHelper.failure(HttpStatus.SERVICE_UNAVAILABLE, "Token manager not available in this service");
        }
        try {
            String token = tokenManager.getAccessToken();
            if (token == null || token.isEmpty()) {
                log.warn("NAC verify: token was null or empty");
                return ResponseHelper.failure(HttpStatus.INTERNAL_SERVER_ERROR, "Token was null or empty");
            }
            String masked = token.length() > 12 ? token.substring(0, 8) + "..." + token.substring(token.length() - 4) : "***";
            log.info("NAC verify: token obtained successfully (masked: {})", masked);
            return ResponseHelper.successWithData(HttpStatus.OK, "Nokia NAC token flow OK", java.util.Map.of("status", "ok", "tokenPrefix", masked));
        } catch (Exception e) {
            log.error("NAC verify failed", e);
            return ResponseHelper.failure(HttpStatus.INTERNAL_SERVER_ERROR, "Nokia NAC token flow failed: " + e.getMessage());
        }
    }
}
