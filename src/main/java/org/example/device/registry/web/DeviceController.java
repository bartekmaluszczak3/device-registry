package org.example.device.registry.web;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.device.registry.domain.Device;
import org.example.device.registry.facade.DeviceFacade;
import org.example.device.registry.web.dto.DeviceRequest;
import org.example.device.registry.web.dto.DeviceResponse;
import org.example.device.registry.web.mapper.WebMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/devices")
@AllArgsConstructor
@Slf4j
public class DeviceController {
    private final DeviceFacade deviceFacade;
    private final WebMapper webMapper;

    @PostMapping()
    public ResponseEntity<DeviceResponse> create(@RequestBody DeviceRequest deviceRequest) {
        log.info("Received create device request");
        Device device = deviceFacade.createDevice(deviceRequest);
        return ResponseEntity.ok(webMapper.toDeviceResponse(device));
    }

    @GetMapping("{meterId}")
    public ResponseEntity<DeviceResponse> getDeviceByMeterId(@PathVariable String meterId) {
        log.info("Received get device by meterId={}", meterId);
        Device device = deviceFacade.getByMeterId(meterId);
        return ResponseEntity.ok(webMapper.toDeviceResponse(device));
    }
}
