package org.example.device.registry.service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.device.registry.domain.Location;
import org.example.device.registry.exception.DatabaseException;
import org.example.device.registry.repository.LocationRepository;
import org.example.device.registry.web.dto.LocationRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@Slf4j
@AllArgsConstructor
public class LocationService {
    private final LocationRepository locationRepository;

    public Location create(LocationRequest locationRequest){
      String locationId = UUID.randomUUID().toString();
      log.debug("Trying to save location with locationId : {}", locationId);
      return locationRepository.create(locationRequest, locationId);

    }

    public List<Location> search(String name, String address) {
        log.debug("Searching location with name : {} and address : {}", name, address);
        return locationRepository.search(name, address);

    }

    public Location findById(String locationId){
        log.debug("Searching location with location id : {}", locationId);
        Location location = locationRepository.findById(locationId);
        if (location == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Location not found"
            );
        }
        return location;

    }
}
