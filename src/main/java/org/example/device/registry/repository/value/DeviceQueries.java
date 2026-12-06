package org.example.device.registry.repository.value;

public class DeviceQueries {
    public static final String CREATE_SQL = """
            INSERT INTO devices (
                meter_id,
                device_type,
                device_status,
                location_id,
                attributes
            )
            VALUES (?, ?, ?, ?, ?::jsonb)
            RETURNING
                id,
                meter_id,
                device_type,
                device_status,
                location_id,
                version,
                attributes,
                created_at,
                updated_at
            """;
}
