package com.juy.recycle_api.web.controllers;

import com.juy.recycle_api.repository.ContainerTypeRepository;
import com.juy.recycle_api.domain.Container_type;
import com.juy.recycle_api.service.ContainerTypeService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ContainerTypeController {

    private final ContainerTypeService containerTypeService;

    public ContainerTypeController(ContainerTypeService containerTypeService) {
        this.containerTypeService = containerTypeService;
    }

    @CrossOrigin(origins = "http://localhost:5173")
    @GetMapping("/container_types")
    public Iterable<Container_type> getAllContainers() {
        return containerTypeService.getAllContainerTypes();
    }
}

