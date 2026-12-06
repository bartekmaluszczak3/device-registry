package org.example.device.registry.web;

import org.example.device.registry.domain.Location;
import org.example.device.registry.service.LocationService;
import org.example.device.registry.shared.IntegrationBase;
import org.example.device.registry.web.dto.DeviceRequest;
import org.example.device.registry.web.dto.DeviceResponse;
import org.example.device.registry.web.dto.LocationRequest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;

public class DeviceControllerTest extends IntegrationBase {

    @Autowired
    private TestRestTemplate testRestTemplate;

    @Autowired
    private LocationService locationService;

    @Test
    void shouldCreateDevice() {
        // given
        LocationRequest locationRequest = sampleLocation();
        Location location = locationService.create(locationRequest);
        DeviceRequest deviceRequest = sampleDevice(location.getLocationId());

        // when
        var response = testRestTemplate.postForEntity("/api/v1/devices", deviceRequest, DeviceResponse.class);


        // then
        Assertions.assertTrue(response.getStatusCode().is2xxSuccessful());
        var body = response.getBody();
        Assertions.assertEquals(deviceRequest.getLocationId(), body.getLocationId());
        Assertions.assertEquals(deviceRequest.getDeviceStatus(), body.getDeviceStatus());
        Assertions.assertEquals(deviceRequest.getMeterId(), body.getMeterId());
        Assertions.assertEquals(deviceRequest.getDeviceType(), body.getDeviceType());
        Assertions.assertEquals(deviceRequest.getAttributes(), body.getAttributes());
    }

    @Test
    void shouldNotCreateDeviceWhenLocationIsNotFound() {
        // given
        DeviceRequest deviceRequest = sampleDevice("dummy");

        // when
        var response = testRestTemplate.postForEntity("/api/v1/devices", deviceRequest, DeviceResponse.class);

        // then
        Assertions.assertEquals(404, response.getStatusCode().value());
    }
}
