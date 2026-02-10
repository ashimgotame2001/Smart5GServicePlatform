package com.service.shared.constants;


public final class NokiaNacConstants {

    private NokiaNacConstants() {
    }


    public static final String DOCS_BASE = "https://networkascode.nokia.io/docs";


    public static final String RAPIDAPI_EU_DOMAIN = "p-eu.rapidapi.com";


    public static final String NETWORK_AS_CODE_BASE_URL = "https://network-as-code." + RAPIDAPI_EU_DOMAIN;


    public static final String NETWORK_AS_CODE_HOST_LEGACY = "network-as-code.nokia.rapidapi.com";


    public static final String AUTHORIZATION_BASE_URL = "https://authorization." + RAPIDAPI_EU_DOMAIN;


    public static final String AUTHORIZATION_HOST = "authorization." + RAPIDAPI_EU_DOMAIN;


    public static final String NAC_AUTH_SERVER_BASE_URL = "https://nac-authorization-server." + RAPIDAPI_EU_DOMAIN;


    public static final String LOCATION_RETRIEVAL_HOST = "location-retrieval." + RAPIDAPI_EU_DOMAIN;


    public static final String LOCATION_VERIFICATION_HOST = "location-verification." + RAPIDAPI_EU_DOMAIN;

    /** Number verification API host */
    public static final String NUMBER_VERIFICATION_HOST = "number-verification." + RAPIDAPI_EU_DOMAIN;

    /** Geofencing subscriptions API host */
    public static final String GEOFENCING_SUBSCRIPTIONS_HOST = "geofencing-subscriptions." + RAPIDAPI_EU_DOMAIN;

    /** Device swap API host */
    public static final String DEVICE_SWAP_HOST = "device-swap." + RAPIDAPI_EU_DOMAIN;

    /** NAC authorization server host (for client credentials endpoint) */
    public static final String NAC_AUTHORIZATION_SERVER_HOST = "nac-authorization-server." + RAPIDAPI_EU_DOMAIN;

    // ---------- API paths (per Nokia NAC API structure) ----------
    /** QoD sessions path: create, list, get, delete sessions */
    public static final String QOD_SESSIONS_PATH = "/qod/v0/sessions";

    /** Client credentials auth path (RapidAPI-specific) */
    public static final String AUTH_CLIENT_CREDENTIALS_PATH = "/auth/clientcredentials";

    /** OAuth2 token path */
    public static final String TOKEN_PATH = "/token";

    /** OAuth2 authorize path (authorization code flow) */
    public static final String OAUTH2_AUTHORIZE_PATH = "/oauth2/authorize";

    // ---------- Device identification (per Nokia docs: Identifying mobile network devices) ----------
    /** Phone number: accepts '+' for country code; no spaces or '()' */
    public static final String PHONE_NUMBER_PATTERN = "^\\+[0-9]{10,15}$";

    /** Simulator phone number prefixes for testing (per Nokia docs) */
    public static final String[] SIMULATOR_PHONE_PREFIXES = {"+358", "+1", "+44"};

    /** NAI type prefix: IMEI */
    public static final String NAI_PREFIX_IMEI = "imei:";

    /** NAI type prefix: ICCID */
    public static final String NAI_PREFIX_ICCID = "iccid:";

    /** NAI type prefix: IMSI */
    public static final String NAI_PREFIX_IMSI = "imsi:";

    // ---------- QoD profile labels (per Nokia docs: QoD sessions - Network as Code QoD profiles) ----------
    public static final String QOD_DOWNLINK_S_UPLINK_S = "DOWNLINK_S_UPLINK_S";
    public static final String QOD_DOWNLINK_S_UPLINK_M = "DOWNLINK_S_UPLINK_M";
    public static final String QOD_DOWNLINK_S_UPLINK_L = "DOWNLINK_S_UPLINK_L";
    public static final String QOD_DOWNLINK_M_UPLINK_S = "DOWNLINK_M_UPLINK_S";
    public static final String QOD_DOWNLINK_M_UPLINK_M = "DOWNLINK_M_UPLINK_M";
    public static final String QOD_DOWNLINK_M_UPLINK_L = "DOWNLINK_M_UPLINK_L";
    public static final String QOD_DOWNLINK_L_UPLINK_S = "DOWNLINK_L_UPLINK_S";
    public static final String QOD_DOWNLINK_L_UPLINK_M = "DOWNLINK_L_UPLINK_M";
    public static final String QOD_DOWNLINK_L_UPLINK_L = "DOWNLINK_L_UPLINK_L";

    /** CAMARA QoS profile labels (per Nokia docs) */
    public static final String QOS_E = "QOS_E";
    public static final String QOS_L = "QOS_L";
    public static final String QOS_M = "QOS_M";
    public static final String QOS_S = "QOS_S";

    /** Default QoD session duration max (24 hours in seconds) */
    public static final int QOD_SESSION_DURATION_MAX_SECONDS = 86400;

    /** Default scope for OAuth2 client credentials */
    public static final String DEFAULT_SCOPE = "read write";
}
