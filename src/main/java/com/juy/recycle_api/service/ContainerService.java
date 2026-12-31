package com.juy.recycle_api.service;

import com.juy.recycle_api.domain.Container;
import com.juy.recycle_api.domain.Location;
import com.juy.recycle_api.domain.Organization;
import com.juy.recycle_api.domain.Container_type;
import com.juy.recycle_api.repository.ContainerRepository;
import com.juy.recycle_api.repository.ContainerTypeRepository;
import com.juy.recycle_api.repository.LocationRepository;
import com.juy.recycle_api.repository.OrganizationRepository;
import com.juy.recycle_api.web.dto.CreateContainerRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ContainerService {

    private final ContainerRepository containerRepository;
    private final ContainerTypeRepository containerTypeRepository;
    private final LocationRepository locationRepository;
    private final OrganizationRepository organizationRepository;

    public ContainerService(
            ContainerRepository containerRepository,
            ContainerTypeRepository containerTypeRepository,
            LocationRepository locationRepository,
            OrganizationRepository organizationRepository
    ) {
        this.containerRepository = containerRepository;
        this.containerTypeRepository = containerTypeRepository;
        this.locationRepository = locationRepository;
        this.organizationRepository = organizationRepository;
    }

    public List<Container> searchContainers(
            Long provinceId,
            Long departmentId,
            Long locationId,
            Long residuoId
    ) {
        return containerRepository.findAllByProvinceIdAndDepartmentIdAndLocationIdAndResiduoId(
                provinceId, departmentId, locationId, residuoId
        );
    }

    @Transactional
    public Container createContainer(CreateContainerRequest request) {
        if (request == null
                || request.containerTypeId() == null
                || request.locationId() == null
                || request.organizationId() == null) {
            throw new IllegalArgumentException(
                    "El contenedor debe incluir los IDs del tipo, ubicación y organización."
            );
        }

        Container_type containerType = containerTypeRepository.findById(request.containerTypeId())
                .orElseThrow(() -> new IllegalArgumentException("No existe el tipo de contenedor indicado."));
        Location location = locationRepository.findById(request.locationId())
                .orElseThrow(() -> new IllegalArgumentException("No existe la ubicación indicada."));
        Organization organization = organizationRepository.findById(request.organizationId())
                .orElseThrow(() -> new IllegalArgumentException("No existe la organización indicada."));

        Container container = new Container();
        container.setContainer_type(containerType);
        container.setLocation(location);
        container.setOrganization(organization);
        container.setLongitude(request.longitude());
        container.setLatitude(request.latitude());
        container.setStreet_description(request.streetDescription());

        return containerRepository.save(container);
    }
}
