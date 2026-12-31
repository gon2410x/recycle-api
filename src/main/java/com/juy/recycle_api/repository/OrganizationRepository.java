package com.juy.recycle_api.repository;

import com.juy.recycle_api.domain.Organization;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(exported = false)
public interface OrganizationRepository extends CrudRepository<Organization, Long> {
}
