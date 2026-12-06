package org.example.device.registry.web.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@AllArgsConstructor
@Getter
@Setter
@Builder
public class DeviceResponse {
    private String meterId;
    private DeviceStatus deviceStatus;
    private DeviceType deviceType;
    private String locationId;
    private Map<String, Object> attributes;
    private Integer version;
}
