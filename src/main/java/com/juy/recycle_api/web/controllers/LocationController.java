package com.juy.recycle_api.web.controllers;

import com.juy.recycle_api.domain.Location;
import com.juy.recycle_api.service.LocationService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class LocationController {

	private final LocationService locationService;

	public LocationController(LocationService locationService) {
		this.locationService = locationService;
	}

//	@GetMapping("/location")
//	public Iterable<Location> getLocations(){
//		return repository.findAll();
//	}


	@CrossOrigin(origins = "http://localhost:5173")
	@GetMapping("/locations/{departmentId}")
	public Iterable<Location> getAllLocationOfADepartment(@PathVariable("departmentId") Long departmentId){
		return locationService.getLocationsByDepartmentId(departmentId);
	}
}
