package com.avadi.police.dsr.controller;

import com.avadi.police.dsr.entity.Location;
import com.avadi.police.dsr.service.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/locations")
public class LocationController {

    @Autowired
    private LocationService locationService;

    @GetMapping("/cities")
    public ResponseEntity<List<Location>> getCities() {
        return ResponseEntity.ok(locationService.getAllCities());
    }

    @GetMapping("/parent/{parentId}")
    public ResponseEntity<List<Location>> getByParent(@PathVariable Integer parentId) {
        return ResponseEntity.ok(locationService.getLocationsByParentId(parentId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Location> getById(@PathVariable Integer id) {
        Location location = locationService.getLocationById(id);
        if (location != null) {
            return ResponseEntity.ok(location);
        }
        return ResponseEntity.notFound().build();
    }
}
