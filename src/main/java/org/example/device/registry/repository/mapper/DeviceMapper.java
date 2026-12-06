package org.example.device.registry.repository.mapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.device.registry.domain.Device;
import org.example.device.registry.web.dto.DeviceStatus;
import org.example.device.registry.web.dto.DeviceType;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.Map;

public class DeviceMapper implements RowMapper<Device> {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public Device mapRow(ResultSet rs, int rowNum) throws SQLException {
        Device device = new Device();

        device.setId(rs.getObject("id", Long.class));
        device.setMeterId(rs.getString("meter_id"));
        device.setDeviceType(DeviceType.valueOf(rs.getString("device_type")));
        device.setDeviceStatus(DeviceStatus.valueOf(rs.getString("device_status")));
        device.setLocationId(rs.getString("location_id"));
        device.setVersion(rs.getObject("version", Integer.class));
        device.setCreatedAt(rs.getObject("created_at", OffsetDateTime.class));
        device.setUpdatedAt(rs.getObject("updated_at", OffsetDateTime.class));

        String attributesJson = rs.getString("attributes");

        try {
            device.setAttributes(
                    objectMapper.readValue(
                            attributesJson,
                            new TypeReference<Map<String, Object>>() {}
                    )
            );
        } catch (JsonProcessingException e) {
            throw new SQLException("Failed to deserialize device attributes", e);
        }

        return device;
    }
}
