package com.juy.recycle_api.repository;

import com.juy.recycle_api.domain.Department;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource(exported = false)
public interface DepartmentRepository extends CrudRepository<Department, Long>{

    List<Department> findByDepartmentName(@Param("department_name") String department_name);

//    @Query(value = "SELECT e.department_name FROM department e JOIN paises p ON e.pais_id = p.id WHERE p.pais_name = :paisName", nativeQuery = true)

    @Query("SELECT d FROM Department d WHERE d.province.id_province = :provinceId")
    List<Department> findAllDepartmentsByProvinceId(@Param("provinceId") Long provinceId);

}
