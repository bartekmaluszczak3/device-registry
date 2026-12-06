package org.example.device.registry.domain;

import lombok.*;
import org.example.device.registry.web.dto.DeviceStatus;
import org.example.device.registry.web.dto.DeviceType;

import java.time.OffsetDateTime;
import java.util.Map;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Device {
    private Long id;
    private String meterId;
    private DeviceStatus deviceStatus;
    private DeviceType deviceType;
    private String locationId;
    private Integer version;
    private Map<String, Object> attributes;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}
