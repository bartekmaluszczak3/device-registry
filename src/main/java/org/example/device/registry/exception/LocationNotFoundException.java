package org.example.device.registry.exception;

public class LocationNotFoundException extends RuntimeException {

    public LocationNotFoundException(String locationId) {
        super("Location not found with id: " + locationId);
    }
}
