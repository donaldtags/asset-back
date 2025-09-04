package com.asset_manager.backend.service;


import com.asset_manager.backend.entity.Location;
import com.asset_manager.backend.repository.LocationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LocationService {

    private final LocationRepository locationRepository;

    public List<Location> getAll() {
        return locationRepository.findAll();
    }

    public Location getById(Long id) {
        return locationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Location not found"));
    }

    public Location create(Location location) {
        return locationRepository.save(location);
    }

    public Location update(Long id, Location updatedLocation) {
        Location location = getById(id);
        location.setName(updatedLocation.getName());
        location.setDescription(updatedLocation.getDescription());
        return locationRepository.save(location);
    }

    public void delete(Long id) {
        locationRepository.deleteById(id);
    }
}
