package org.example.device.registry.repository.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.example.device.registry.domain.Device;
import org.example.device.registry.repository.DeviceRepository;
import org.example.device.registry.repository.mapper.DeviceMapper;
import org.example.device.registry.repository.value.DeviceQueries;
import org.example.device.registry.web.dto.DeviceRequest;
import org.postgresql.util.PGobject;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Connection;
import java.sql.PreparedStatement;

@Slf4j
@Repository
public class DeviceRepositoryPostgres implements DeviceRepository {

    private final JdbcTemplate jdbc;
    private final DeviceMapper deviceMapper;

    public DeviceRepositoryPostgres(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        this.deviceMapper = new DeviceMapper();
    }

    @Transactional
    @Override
    public Device create(DeviceRequest request) {
        log.info("Trying to create device in the database");
        return jdbc.query(
                        (Connection connection) -> {
                            PreparedStatement ps = connection.prepareStatement(
                                    DeviceQueries.CREATE_SQL
                            );

                            ps.setString(1, request.getMeterId());
                            ps.setString(2, request.getDeviceType().name());
                            ps.setString(3, request.getDeviceStatus().name());
                            ps.setString(4, request.getLocationId());
                            ps.setObject(
                                    5,
                                    new PGobject() {{
                                        setType("jsonb");
                                        try {
                                            setValue(new ObjectMapper().writeValueAsString(request.getAttributes()));
                                        } catch (JsonProcessingException e) {
                                            log.error("Cannot parse attributes");
                                        }
                                    }}
                            );
                            return ps;
                        },
                        deviceMapper
                ).stream()
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(
                        "INSERT did not return the created device"
                ));
    }

    @Override
    public Device getByMeterId(String meterId) {
        log.info("Trying to find device");
        return jdbc.query(
                        (Connection connection) -> {
                            PreparedStatement ps = connection.prepareStatement(DeviceQueries.FIND_BY_METER_ID);
                            ps.setString(1, meterId);
                            return ps;
                        },
                        deviceMapper
                ).stream()
                .findFirst()
                .orElse(null);
    }
}
