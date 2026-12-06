package org.example.device.registry.facade;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.device.registry.domain.Device;
import org.example.device.registry.service.DeviceService;
import org.example.device.registry.service.LocationService;
import org.example.device.registry.web.dto.DeviceRequest;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@AllArgsConstructor
public class DeviceFacade {
    private final DeviceService deviceService;
    private final LocationService locationService;

    public Device createDevice(DeviceRequest deviceRequest) {
        log.info("Creating device with meterId = {}", deviceRequest.getMeterId());
        locationService.findById(deviceRequest.getLocationId());
        return deviceService.create(deviceRequest);
    }
}
