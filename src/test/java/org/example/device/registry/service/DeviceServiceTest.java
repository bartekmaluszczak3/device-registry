package org.example.device.registry.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.device.registry.domain.Device;
import org.example.device.registry.domain.Location;
import org.example.device.registry.shared.IntegrationBase;
import org.example.device.registry.web.dto.DeviceRequest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.postgresql.util.PGobject;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Map;

public class DeviceServiceTest extends IntegrationBase {

    @Autowired
    DeviceService deviceService;

    @Autowired
    LocationService locationService;

    @Test
    void shouldCreateDevice() throws JsonProcessingException {
        // given
        Location location = locationService.create(sampleLocation());
        DeviceRequest deviceRequest = sampleDevice(location.getLocationId());

        // when
        deviceService.create(deviceRequest);

        // then
        var devices = getAllDevices();
        Assertions.assertEquals(1, devices.size());
        var persistedDevice = devices.get(0);
        Assertions.assertEquals("meter-001", persistedDevice.get("meter_id"));
        Assertions.assertEquals("ACTIVE", persistedDevice.get("device_status"));
        Assertions.assertEquals("EV_CHARGER", persistedDevice.get("device_type"));
        Assertions.assertEquals(location.getLocationId(), persistedDevice.get("location_id"));

        PGobject pgobject = (PGobject) persistedDevice.get("attributes");
        Map<String, String> attributes = new ObjectMapper().readValue(pgobject.getValue(),
                new TypeReference<Map<String, String>>() {});
        Assertions.assertEquals("3", attributes.get("phase"));
        Assertions.assertEquals("11.0", attributes.get("ratedPower"));
    }
}
