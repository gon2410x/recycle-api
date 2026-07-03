package com.juy.recycle_api.web.controllers;

import com.juy.recycle_api.domain.Location;
import com.juy.recycle_api.domain.Organization;
import com.juy.recycle_api.repository.LocationRepository;
import com.juy.recycle_api.repository.OrganizationRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


@RestController
@Tag(name = "organization-controller ", description = " - It contains all the operations that can be performed with Organizations. An ADMIN role is required to use them.")
public class OrganizationController {
    private final OrganizationRepository organizationRepository;
    private final LocationRepository locationRepository;


    public OrganizationController(OrganizationRepository organizationRepositor, LocationRepository locationRepository) {
        this.organizationRepository = organizationRepositor;
        this.locationRepository = locationRepository;
    }

    @Operation(summary = "List all Organizations", description = "List All Organizations: This endpoint allows access to a list of all registered Organizations with their corresponding details.")
    @CrossOrigin(origins = "http://localhost:5173")
    @GetMapping("/organizations")
    public Iterable<Organization> getAllOrganizations() {
        return organizationRepository.findAll();
    }

    @Operation(summary = "Register a new Organization", description = "Register a New Organization")
    @CrossOrigin(origins =  "http://localhost:5173")
    @PostMapping("/organizations/register")
    @PreAuthorize("hasRole('ADMIN')")
    public Organization createOrganization(@RequestBody Organization organization){

        if (organization.getLocation() != null && organization.getLocation().getLocation_name() != null) {
            final String locationName = organization.getLocation().getLocation_name();
            final String departmentName = organization.getLocation().getDepartment().getDepartment_name();
            final String provinceName = organization.getLocation().getDepartment().getProvince().getProvince_name();

            Long existingIdLocation = organizationRepository.findLocationByProvinceByDepartmentByLocation(provinceName, departmentName, locationName);

            if(existingIdLocation != null){
                Location location = locationRepository.findById(existingIdLocation)
                        .orElseThrow(() -> new IllegalArgumentException("Location with ID " + existingIdLocation + " not found."));

                organization.setLocation(location);
            } else {
                throw new IllegalArgumentException("La información de la Location es requerida para crear una Organización.");
            }
        }

        return organizationRepository.save(organization);
    }

    @Operation(summary = "Update an existing Organization", description = "Update an Organization")
    @PatchMapping("/organizations/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Organization editOrganization(@PathVariable Long id, @RequestBody Organization organizationUpdate){
        System.out.println("este es el valor de id : " +id);
        Organization organization = organizationRepository.findById(id).orElse(null);

        if(organization == null){
            throw new IllegalArgumentException("Organization with : " + id + " not found.");
        }

        if(organizationUpdate.getOrganization_name() != null){
            organization.setOrganization_name(organizationUpdate.getOrganization_name());
        }

        if(organizationUpdate.getEmail() != null){
            organization.setEmail(organizationUpdate.getEmail());
        }

        if(organizationUpdate.getOrganization_type() != null){
            organization.setOrganization_type(organizationUpdate.getOrganization_type());
        }

        if(organizationUpdate.getPhone() != null){
            organization.setPhone(organizationUpdate.getPhone());
        }

        if (organizationUpdate.getLocation() != null && organizationUpdate.getLocation().getLocation_name() != null) {
            final String locationName = organizationUpdate.getLocation().getLocation_name();
            final String departmentName = organizationUpdate.getLocation().getDepartment().getDepartment_name();
            final String provinceName = organizationUpdate.getLocation().getDepartment().getProvince().getProvince_name();

            Long idLocation = organizationRepository.findLocationByProvinceByDepartmentByLocation(provinceName, departmentName, locationName);

            if(idLocation != null){
                Location newLocation = locationRepository.findById(idLocation)
                                        .orElseThrow(() -> new IllegalArgumentException("Location with ID " + idLocation + " not found."));
                organization.setLocation(newLocation);
            } else {
                System.out.println("No se encontró una Location para los parámetros dados.");
            }
        }

        return organizationRepository.save(organization);
    }

    @Operation(summary = "Eliminates an existing Organization", description = "Eliminates an Organization")
    @DeleteMapping("/organizations/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Organization deleteOrganization(@PathVariable Long id){
        Organization existingOrganization = organizationRepository.findById(id).orElse(null);
        System.out.println("---------->> : " +existingOrganization.getId_organization() + existingOrganization.getOrganization_name());
        if(existingOrganization != null){
            organizationRepository.deleteById(id);
        } else {
            throw new IllegalArgumentException("Organization with ID " + id + " not found.");
        }

        return existingOrganization;
    }
}
