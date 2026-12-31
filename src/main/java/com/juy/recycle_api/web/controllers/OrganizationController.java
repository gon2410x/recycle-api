package com.juy.recycle_api.web.controllers;

import com.juy.recycle_api.domain.Organization;
import com.juy.recycle_api.service.OrganizationService;
import com.juy.recycle_api.web.dto.CreateOrganizationRequest;
import com.juy.recycle_api.web.dto.UpdateOrganizationRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


@RestController
@Tag(name = "organization-controller ", description = " - It contains all the operations that can be performed with Organizations. An ADMIN role is required to use them.")
public class OrganizationController {
    private final OrganizationService organizationService;

    public OrganizationController(OrganizationService organizationService) {
        this.organizationService = organizationService;
    }

    @Operation(summary = "List all Organizations", description = "List All Organizations: This endpoint allows access to a list of all registered Organizations with their corresponding details.")
    @CrossOrigin(origins = "http://localhost:5173")
    @GetMapping("/organizations")
    public Iterable<Organization> getAllOrganizations() {
        return organizationService.getAllOrganizations();
    }


    @Operation(summary = "Register a new Organization", description = "Register a New Organization")
    @CrossOrigin(origins =  "http://localhost:5173")
    @PostMapping("/organizations/register")
    @PreAuthorize("hasRole('ADMIN')")
    public Organization createOrganization(@RequestBody CreateOrganizationRequest request){
        return organizationService.createOrganization(request);
    }

    @Operation(summary = "Update an existing Organization", description = "Update an Organization")
    @PatchMapping("/organizations/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Organization editOrganization(@PathVariable Long id, @RequestBody UpdateOrganizationRequest organizationUpdate){
        return organizationService.editOrganization(id, organizationUpdate);
    }

    @Operation(summary = "Eliminates an existing Organization", description = "Eliminates an Organization")
    @DeleteMapping("/organizations/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Organization deleteOrganization(@PathVariable Long id){
        return organizationService.deleteOrganization(id);
    }
}
