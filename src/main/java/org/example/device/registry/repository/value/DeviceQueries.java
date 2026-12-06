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
            RETURNING *

            """;
    public static final String FIND_BY_METER_ID = """
             SELECT *
                    FROM devices
                    WHERE meter_id = ?;
            """;
}
