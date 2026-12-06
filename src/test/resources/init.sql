CREATE TABLE locations (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    location_id    VARCHAR(50)  NOT NULL UNIQUE,
    name          VARCHAR(150) NOT NULL,
    address       VARCHAR(255),
    latitude       DOUBLE PRECISION,
    longitude       DOUBLE PRECISION,
    created_at    TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE devices (
    id            BIGINT   GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    meter_id      VARCHAR(50)  NOT NULL UNIQUE,
    device_type   VARCHAR(30)  NOT NULL CHECK (device_type IN
                  ('SMART_METER', 'SOLAR_PANEL', 'WIND_TURBINE', 'EV_CHARGER', 'BATTERY_STORAGE')),
    device_status VARCHAR(20)  NOT NULL DEFAULT 'ACTIVE' CHECK (device_status IN
                  ('ACTIVE', 'INACTIVE', 'MAINTENANCE')),
    location_id   VARCHAR(50) REFERENCES locations(location_id),
    version       INT      NOT NULL DEFAULT 0,
    attributes    JSONB       NOT NULL DEFAULT '{}'::jsonb,
    created_at    TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at    TIMESTAMPTZ  NOT NULL DEFAULT now()
);
CREATE INDEX idx_devices_type_status ON devices (device_type, device_status);
CREATE INDEX idx_devices_location ON devices (location_id);
