package org.example.device.registry.shared;

import org.example.device.registry.Application;
import org.example.device.registry.web.dto.DeviceRequest;
import org.example.device.registry.web.dto.DeviceStatus;
import org.example.device.registry.web.dto.DeviceType;
import org.example.device.registry.web.dto.LocationRequest;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

import java.util.List;
import java.util.Map;


@SpringBootTest(classes = Application.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public abstract class IntegrationBase {

    private static final DockerImageName TIMESCALE_IMAGE =
            DockerImageName.parse("timescale/timescaledb:2.17.2-pg15")
                    .asCompatibleSubstituteFor("postgres");

    protected static final PostgreSQLContainer<?> postgres =
            new PostgreSQLContainer<>(TIMESCALE_IMAGE)
                    .withDatabaseName("test_gridflow")
                    .withUsername("test")
                    .withPassword("test")
                    .withInitScript("init.sql");
    static {
        postgres.start();
    }


    @BeforeEach
    void beforeEach() {
        clear();
    }

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add(
                "spring.datasource.url",
                postgres::getJdbcUrl
        );
        registry.add(
                "spring.datasource.username",
                postgres::getUsername
        );
        registry.add(
                "spring.datasource.password",
                postgres::getPassword
        );
        registry.add(
                "spring.datasource.driver-class-name",
                () -> "org.postgresql.Driver"
        );

    }

    @Autowired
    protected JdbcTemplate jdbcTemplate;

    protected void clear() {
        jdbcTemplate.update("""
            DELETE FROM devices;
            DELETE FROM locations;
        """);
    }

    protected List<Map<String, Object>> getAllDevices() {
        return jdbcTemplate.queryForList(
                "SELECT * FROM devices"
        );
    }

    protected List<Map<String, Object>> getAllLocations() {
        return jdbcTemplate.queryForList(
                "SELECT * FROM locations"
        );
    }

    protected LocationRequest sampleLocation() {
        return sampleLocation("address", "name");
    }

    protected DeviceRequest sampleDevice(String locationId) {
        return DeviceRequest.builder()
                .locationId(locationId)
                .deviceStatus(DeviceStatus.ACTIVE)
                .deviceType(DeviceType.EV_CHARGER)
                .attributes(Map.of("ratedPower", "11.0", "phase", "3"))
                .meterId("meter-001")
                .build();
    }

    protected LocationRequest sampleLocation(String address, String name) {
        return LocationRequest.builder()
                .address(address)
                .name(name)
                .latitude(10.0)
                .longitude(12.0)
                .build();
    }
}

