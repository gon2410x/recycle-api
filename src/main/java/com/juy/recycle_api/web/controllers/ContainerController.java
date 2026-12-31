package com.juy.recycle_api.web.controllers;

import com.juy.recycle_api.domain.Container;
import com.juy.recycle_api.service.ContainerService;
import com.juy.recycle_api.web.dto.CreateContainerRequest;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping()
public class ContainerController {

	private final ContainerService containerService;

	public ContainerController(ContainerService containerService) {
		this.containerService = containerService;
	}

	@CrossOrigin(origins = "http://localhost:5173")
	@GetMapping("/containers/search")
	@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
	public Iterable<Container> getContainers(
			@RequestParam Long provinceId,
			@RequestParam Long departmentId,
			@RequestParam Long locationId,
			@RequestParam Long residuoId) {
		return containerService.searchContainers(provinceId, departmentId, locationId, residuoId);
	}

	@CrossOrigin(origins = "http://localhost:5173")
	@PostMapping("/containers/register")
	@PreAuthorize("hasRole('ADMIN')")
	public Container createContainer(@RequestBody CreateContainerRequest request) {
		return containerService.createContainer(request);
	}
}
