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

    final String query = "SELECT * FROM container " +
                         "JOIN location ON location = id_location "+
                         "JOIN department ON department = id_department " +
                         "JOIN province ON province = id_province " +
                         "JOIN container_type ON container_type = id_container_type " +
                         "WHERE location_name = :locationName AND " +
                                "department_name = :departmentName AND " +
                                "province_name = :provinceName AND " +
                                "residuo = :residuo";
    @RestResource(exported = false)
    @Query(value = query, nativeQuery = true)
    List<Container> findAllContainerByProvinceByDepartmentByLocationByResiduo
            (@Param("provinceName") String provinceName,
             @Param("departmentName") String departmentName,
             @Param("locationName") String locationName,
             @Param("residuo") String residuo);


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
