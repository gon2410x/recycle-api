package com.juy.recycle_api.service;

import com.juy.recycle_api.domain.Location;
import com.juy.recycle_api.repository.LocationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class LocationService {

    private final LocationRepository locationRepository;

    public LocationService(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    public List<Location> getLocationsByDepartmentId(Long departmentId) {
        return locationRepository.findAllLocationOfADepartment(departmentId);
    }
}
