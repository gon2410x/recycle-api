package com.juy.recycle_api.service;

import com.juy.recycle_api.web.dto.CreateOrganizationRequest;
import com.juy.recycle_api.web.dto.UpdateOrganizationRequest;
import com.juy.recycle_api.domain.Location;
import com.juy.recycle_api.domain.Organization;
import com.juy.recycle_api.repository.LocationRepository;
import com.juy.recycle_api.repository.OrganizationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class OrganizationService {

    private final OrganizationRepository organizationRepository;
    private final LocationRepository locationRepository;

    public OrganizationService(
            OrganizationRepository organizationRepository,
            LocationRepository locationRepository
    ) {
        this.organizationRepository = organizationRepository;
        this.locationRepository = locationRepository;
    }

    public Iterable<Organization> getAllOrganizations() {
        return organizationRepository.findAll();
    }

    @Transactional
    public Organization createOrganization(CreateOrganizationRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Los datos de la organización son requeridos.");
        }
        if (request.locationId() == null) {
            throw new IllegalArgumentException("El ID de la ubicación es requerido.");
        }

        Location location = locationRepository.findById(request.locationId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe una ubicación con ID " + request.locationId() + "."
                ));

        Organization organization = new Organization();
        organization.setOrganization_name(request.organizationName());
        organization.setPhone(request.phone());
        organization.setEmail(request.email());
        organization.setOrganization_type(request.organizationType());
        organization.setLocation(location);
        return organizationRepository.save(organization);
    }

    @Transactional
    public Organization editOrganization(Long id, UpdateOrganizationRequest organizationUpdate) {
        if (organizationUpdate == null) {
            throw new IllegalArgumentException("Los datos de actualización son requeridos.");
        }

        Organization organization = organizationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Organization with ID " + id + " not found."));

        if (organizationUpdate.organizationName() != null) {
            organization.setOrganization_name(organizationUpdate.organizationName());
        }
        if (organizationUpdate.email() != null) {
            organization.setEmail(organizationUpdate.email());
        }
        if (organizationUpdate.organizationType() != null) {
            organization.setOrganization_type(organizationUpdate.organizationType());
        }
        if (organizationUpdate.phone() != null) {
            organization.setPhone(organizationUpdate.phone());
        }
        if (organizationUpdate.locationId() != null) {
            Location location = locationRepository.findById(organizationUpdate.locationId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "No existe una ubicación con ID " + organizationUpdate.locationId() + "."
                    ));
            organization.setLocation(location);
        }

        return organizationRepository.save(organization);
    }

    @Transactional
    public Organization deleteOrganization(Long id) {
        Organization organization = organizationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Organization with ID " + id + " not found."));

        organizationRepository.deleteById(id);
        return organization;
    }
}
