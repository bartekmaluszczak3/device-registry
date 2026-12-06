package org.example.device.registry.service;

import lombok.AllArgsConstructor;
import org.example.device.registry.domain.Device;
import org.example.device.registry.repository.DeviceRepository;
import org.example.device.registry.web.dto.DeviceRequest;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DeviceService {

    private final DeviceRepository deviceRepository;
    public Device create(DeviceRequest deviceRequest) {
        return deviceRepository.create(deviceRequest);
    }

    public Device getByMeterId(String meterId) {
        return deviceRepository.getByMeterId(meterId);
    }
}
