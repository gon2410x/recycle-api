package com.juy.recycle_api.repository;

import com.juy.recycle_api.domain.Container;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import java.util.List;

@RepositoryRestResource()
//@RepositoryRestResource(path = "admin/containers")
public interface ContainerRepository extends CrudRepository<Container, Long> {

    @RestResource(exported = false)
    @Query("SELECT c FROM Container c " +
            "WHERE c.location.department.province.id_province = :provinceId " +
            "AND c.location.department.id_department = :departmentId " +
            "AND c.location.id_location = :locationId " +
            "AND c.container_type.id_container_type = :residuoId")
    List<Container> findAllByProvinceIdAndDepartmentIdAndLocationIdAndResiduoId(
            @Param("provinceId") Long provinceId,
            @Param("departmentId") Long departmentId,
            @Param("locationId") Long locationId,
            @Param("residuoId") Long residuoId);


    final String queryResidue = "SELECT id_container_type FROM container_type " +
                                "WHERE residuo =:residue";
    @RestResource(exported = false)
    @Query(value = queryResidue, nativeQuery = true)
   Long findContainerByResidue(@Param("residue") String residue);

    final String queryOrganizationName =
            "SELECT id_organization FROM organization " +
            "WHERE organization_name =:organizationName";
    @RestResource(exported = false)
    @Query(value = queryOrganizationName, nativeQuery = true)
    Long findOrganizationByOrganizationName(@Param("organizationName") String organizationName);

    final String queryLocation =
            "SELECT id_location FROM location " +
            "JOIN department ON department = id_department " +
            "JOIN province ON province = id_province " +
            "WHERE location_name = :locationName AND department_name = :departmentName AND province_name = :provinceName";
    @RestResource(exported = false)
    @Query(value = queryLocation, nativeQuery = true)
    Long findLocationByProvinceByDepartmentByLocation(@Param("provinceName") String provinceName, @Param("departmentName") String departmentName, @Param("locationName") String locationName);
}
