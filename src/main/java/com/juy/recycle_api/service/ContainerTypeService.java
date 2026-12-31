package com.juy.recycle_api.service;

import com.juy.recycle_api.domain.Container_type;
import com.juy.recycle_api.repository.ContainerTypeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ContainerTypeService {

    private final ContainerTypeRepository containerTypeRepository;

    public ContainerTypeService(ContainerTypeRepository containerTypeRepository) {
        this.containerTypeRepository = containerTypeRepository;
    }

    public Iterable<Container_type> getAllContainerTypes() {
        return containerTypeRepository.findAll();
    }
}
