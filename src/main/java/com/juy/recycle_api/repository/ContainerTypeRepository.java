package com.juy.recycle_api.repository;

import com.juy.recycle_api.domain.Container_type;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(exported = false)
public interface ContainerTypeRepository extends CrudRepository<Container_type, Long> {
//   List<Container_type> findAll();
}
