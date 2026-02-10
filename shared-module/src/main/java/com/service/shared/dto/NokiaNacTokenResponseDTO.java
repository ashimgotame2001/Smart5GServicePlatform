package com.service.shared.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for Nokia NAC OAuth2 Token Response.
 * OAuth2 token endpoints return snake_case (access_token, token_type, expires_in, etc.).
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class NokiaNacTokenResponseDTO {

    /**
     * Access token
     */
    @JsonProperty("access_token")
    private String accessToken;

    /**
     * Token type (usually "Bearer")
     */
    @JsonProperty("token_type")
    private String tokenType;

    /**
     * Expires in (seconds)
     */
    @JsonProperty("expires_in")
    private Integer expiresIn;

    /**
     * Refresh token
     */
    @JsonProperty("refresh_token")
    private String refreshToken;

    /**
     * Scope
     */
    @JsonProperty("scope")
    private String scope;

    /**
     * ID token (for OpenID Connect)
     */
    @JsonProperty("id_token")
    private String idToken;
}
