package org.example.device.registry.facade;

import org.example.device.registry.domain.Device;
import org.example.device.registry.domain.Location;
import org.example.device.registry.exception.DeviceNotFoundException;
import org.example.device.registry.exception.LocationNotFoundException;
import org.example.device.registry.service.LocationService;
import org.example.device.registry.shared.IntegrationBase;
import org.example.device.registry.web.dto.DeviceRequest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

public class DeviceFacadeTest extends IntegrationBase {

    @Autowired
    DeviceFacade deviceFacade;
    @Autowired
    LocationService locationService;

    @Test
    void shouldCreateDevice() {
        // given
        Location location = locationService.create(sampleLocation());
        DeviceRequest deviceRequest = sampleDevice(location.getLocationId());

        // when
        Device device = deviceFacade.createDevice(deviceRequest);

        // then
        Assertions.assertEquals(deviceRequest.getMeterId(), device.getMeterId());
        Assertions.assertEquals(deviceRequest.getLocationId(), device.getLocationId());
        Assertions.assertEquals(deviceRequest.getDeviceType(), device.getDeviceType());
        Assertions.assertEquals(deviceRequest.getDeviceStatus(), device.getDeviceStatus());
        Assertions.assertEquals(deviceRequest.getAttributes(), device.getAttributes());
    }

    @Test
    void shouldThrowErrorWhenLocationIsNotFound() {
        // given
        DeviceRequest deviceRequest = sampleDevice("fake-id");

        // when and then
        Assertions.assertThrows(LocationNotFoundException.class, ()-> deviceFacade.createDevice(deviceRequest));
    }

    @Test
    void shouldFindDeviceByMeterId() {
        // given
        Location location = locationService.create(sampleLocation());
        DeviceRequest deviceRequest = sampleDevice(location.getLocationId());
        deviceFacade.createDevice(deviceRequest);

        // when
        Device device = deviceFacade.getByMeterId(deviceRequest.getMeterId());

        // then
        Assertions.assertEquals(deviceRequest.getMeterId(), device.getMeterId());
        Assertions.assertEquals(deviceRequest.getLocationId(), device.getLocationId());
        Assertions.assertEquals(deviceRequest.getDeviceType(), device.getDeviceType());
        Assertions.assertEquals(deviceRequest.getDeviceStatus(), device.getDeviceStatus());
        Assertions.assertEquals(deviceRequest.getAttributes(), device.getAttributes());
    }

    @Test
    void shouldThrowErrorWhenDeviceIsNotFound() {
        // when and then
        Assertions.assertThrows(DeviceNotFoundException.class, ()-> deviceFacade.getByMeterId("fake-id"));
    }
}
