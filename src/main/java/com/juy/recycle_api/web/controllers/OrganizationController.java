package com.juy.recycle_api.web.controllers;

import com.juy.recycle_api.domain.Organization;
import com.juy.recycle_api.repository.OrganizationRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
public class OrganizationController {
    private final OrganizationRepository organizationRepository;


    public OrganizationController(OrganizationRepository organizationRepositor) {
        this.organizationRepository = organizationRepositor;
    }

    @CrossOrigin(origins = "http://localhost:5173")
    @GetMapping("/organizations")
    public Iterable<Organization> getAllOrganizations() {
        return organizationRepository.findAll();
    }

    @CrossOrigin(origins =  "http://localhost:5173")
    @PostMapping("/organizations/register")
    @PreAuthorize("hasRole('ADMIN')")
    public Organization createOrganization(@RequestBody Organization organization){

        final String organizationName = organization.getOrganization_name();
        final String organizationType = organization.getOrganization_type();
        final String email = organization.getEmail();
        final String phone = organization.getPhone();
        final String location = organization.getLocation().getLocation_name();
        final String department = organization.getLocation().getDepartment().getDepartment_name();
        final String province = organization.getLocation().getDepartment().getProvince().getProvince_name();

        Long id_location = organizationRepository.findLocationByProvinceByDepartmentByLocation(province, department, location);
        organization.getLocation().getDepartment().getProvince().setProvince_name(null);
        organization.getLocation().getDepartment().setDepartment_name(null);
        organization.getLocation().setLocation_name(null);
        organization.getLocation().setId_location(id_location);

        return organizationRepository.save(organization);

//        return organization;
    }
}
