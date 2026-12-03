package org.example.device.registry.web;

import org.example.device.registry.domain.Location;
import org.example.device.registry.service.LocationService;
import org.example.device.registry.shared.IntegrationBase;
import org.example.device.registry.web.dto.LocationRequest;
import org.example.device.registry.web.dto.LocationResponse;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;

public class LocationControllerTest extends IntegrationBase {

    @Autowired
    private TestRestTemplate testRestTemplate;

    @Autowired
    private LocationService locationService;


    @Test
    void shouldCreateLocation() {
        // given
        LocationRequest locationRequest = sampleLocation();

        // when
        var locationResponseResponseEntity = testRestTemplate.postForEntity("/api/v1/locations", locationRequest, LocationResponse.class);


        // then
        Assertions.assertTrue(locationResponseResponseEntity.getStatusCode().is2xxSuccessful());
        var body = locationResponseResponseEntity.getBody();
        Assertions.assertEquals("address", body.getAddress());
        Assertions.assertEquals("name", body.getName());
        Assertions.assertEquals(10.0, body.getLatitude());
        Assertions.assertEquals(12.0, body.getLongitude());
        Assertions.assertNotNull(body.getLocationId());
        Assertions.assertNotNull(body.getCreatedAt());
    }

    @Test
    void shouldFindLocationById() {
        // given
        Location location = locationService.create(sampleLocation());

        // when
        String url = "/api/v1/locations/" + location.getLocationId();
        var response = testRestTemplate.getForEntity(url, LocationResponse.class);

        Assertions.assertTrue(response.getStatusCode().is2xxSuccessful());
        var body = response.getBody();
        Assertions.assertEquals("address", body.getAddress());
        Assertions.assertEquals("name", body.getName());
        Assertions.assertEquals(10.0, body.getLatitude());
        Assertions.assertEquals(12.0, body.getLongitude());
        Assertions.assertNotNull(body.getLocationId());
        Assertions.assertNotNull(body.getCreatedAt());
    }

    @Test
    void shouldReturn404WhenLocationIsNotFound() {
        // when
        String url = "/api/v1/locations/fake-id";
        var response = testRestTemplate.getForEntity(url, LocationResponse.class);

        Assertions.assertEquals(404, response.getStatusCode().value());
    }
}
