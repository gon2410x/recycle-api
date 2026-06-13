package com.juy.recycle_api.repository;

import com.juy.recycle_api.domain.Location;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource(exported = false)
public interface LocationRepository extends CrudRepository<Location, Long> {

    @Query(value = "SELECT * FROM location JOIN department ON department = id_department WHERE department_name = :departmentName", nativeQuery = true)
    List<Location> findAllLocationOfADepartment(@Param("departmentName") String departmentName);
}
