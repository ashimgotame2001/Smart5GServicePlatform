package com.service.shared.util;

import com.service.shared.constants.NokiaNacConstants;

import java.util.regex.Pattern;

/**
 * Validation utilities aligned with Nokia Network as Code documentation.
 * <p>
 * Phone number: accepts '+' for country code; no spaces or '()'.
 * See <a href="https://networkascode.nokia.io/docs/general-concepts/identifying-devices">Identifying mobile network devices</a>.
 */
public final class NokiaNacValidationUtil {

    private static final Pattern PHONE_NUMBER_PATTERN = Pattern.compile(NokiaNacConstants.PHONE_NUMBER_PATTERN);

    private NokiaNacValidationUtil() {
    }

    /**
     * Validate phone number per Nokia NAC format: '+' and country code, no spaces or '()'.
     *
     * @param phoneNumber the phone number string (e.g. +358401234567)
     * @return true if valid
     */
    public static boolean isValidPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isEmpty()) {
            return false;
        }
        String normalized = phoneNumber.trim();
        return PHONE_NUMBER_PATTERN.matcher(normalized).matches();
    }

    /**
     * Normalize phone number: trim and ensure no spaces or parentheses.
     * Does not add '+' if missing; use only for cleaning input that is already in E.164-like form.
     *
     * @param phoneNumber raw input
     * @return normalized string or null if input is null
     */
    public static String normalizePhoneNumber(String phoneNumber) {
        if (phoneNumber == null) {
            return null;
        }
        return phoneNumber.trim().replaceAll("[\\s()]", "");
    }

    /**
     * Check if the phone number uses a Nokia NAC simulator prefix (for testing).
     *
     * @param phoneNumber the phone number (e.g. +358401234567)
     * @return true if it starts with a simulator prefix
     */
    public static boolean isSimulatorPhoneNumber(String phoneNumber) {
        if (phoneNumber == null) {
            return false;
        }
        String normalized = normalizePhoneNumber(phoneNumber);
        for (String prefix : NokiaNacConstants.SIMULATOR_PHONE_PREFIXES) {
            if (normalized.startsWith(prefix)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Validate QoD profile label (Network as Code or CAMARA).
     *
     * @param profile profile string (e.g. DOWNLINK_M_UPLINK_M, QOS_L)
     * @return true if non-null and non-empty (strict enum check can be added if needed)
     */
    public static boolean isValidQodProfile(String profile) {
        return profile != null && !profile.trim().isEmpty();
    }
}
