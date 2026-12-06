package org.example.device.registry.exception;

public class DeviceNotFoundException extends RuntimeException {

    public DeviceNotFoundException(String meterId) {
        super("Device not found with meter id: " + meterId);
    }
}
