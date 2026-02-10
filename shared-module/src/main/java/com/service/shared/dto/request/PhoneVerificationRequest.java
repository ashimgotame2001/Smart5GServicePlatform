package com.service.shared.dto.request;

import lombok.Data;

/**
 * Request for Nokia NAC Number Verification API.
 * Phone number per Nokia docs: '+' and country code, no spaces or '()'.
 * See https://networkascode.nokia.io/docs/general-concepts/identifying-devices
 */
@Data
public class PhoneVerificationRequest {

    /** Phone number in E.164-like form: + and country code, no spaces or parentheses */
    private String phoneNumber;
    private String hashedPhoneNumber;
}
