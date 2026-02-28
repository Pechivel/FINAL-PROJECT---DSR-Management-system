package com.avadi.police.dsr.service;

import com.avadi.police.dsr.entity.Location;
import com.avadi.police.dsr.entity.LocationType;
import com.avadi.police.dsr.repository.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LocationService {

    @Autowired
    private LocationRepository locationRepository;

    public List<Location> getAllCities() {
        return locationRepository.findByType(LocationType.CITY);
    }

    public List<Location> getLocationsByParentId(Integer parentId) {
        return locationRepository.findByParentId(parentId);
    }

    public Location getLocationById(Integer id) {
        return locationRepository.findById(id).orElse(null);
    }
}
