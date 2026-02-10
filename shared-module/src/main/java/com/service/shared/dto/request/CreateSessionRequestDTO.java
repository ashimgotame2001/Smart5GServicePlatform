package com.service.shared.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request for creating a Nokia NAC QoD (Quality on Demand) session.
 * qosProfile: Network as Code labels (e.g. DOWNLINK_M_UPLINK_M) or CAMARA (QOS_E, QOS_L, QOS_M, QOS_S).
 * duration: seconds, max 86400 (24h). See https://networkascode.nokia.io/docs/quality-on-demand/qod-sessions
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateSessionRequestDTO {
    private DeviceInfoDTO device;
    private ApplicationServerDTO applicationServer;
    /** QoD profile label (e.g. DOWNLINK_M_UPLINK_M, QOS_L) */
    private String qosProfile;
    /** Session duration in seconds (max 86400) */
    private Integer duration;
}
