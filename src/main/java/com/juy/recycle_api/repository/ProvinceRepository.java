package com.juy.recycle_api.repository;

import com.juy.recycle_api.domain.Province;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(exported = false)
public interface ProvinceRepository extends CrudRepository<Province, Long> {

//    List<Department> findByProvince(String provinceName);
}
