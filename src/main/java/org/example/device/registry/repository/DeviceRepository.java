package org.example.device.registry.repository;

import org.example.device.registry.domain.Device;
import org.example.device.registry.web.dto.DeviceRequest;

public interface DeviceRepository {

    Device create(DeviceRequest deviceRequest);

    Device getByMeterId(String meterId);
}
